package com.URLShortner.demo.service;

import com.URLShortner.demo.dto.UrlRequest;
import com.URLShortner.demo.dto.UrlResponse;
import com.URLShortner.demo.entity.Url;
import com.URLShortner.demo.exception.UrlNotFoundException;
import com.URLShortner.demo.repository.UrlRepository;
import com.URLShortner.demo.util.ShortCodeGenerator;
import java.time.LocalDateTime;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UrlServiceImpl implements UrlService {

    private final UrlRepository urlRepository;
    private final ShortCodeGenerator shortCodeGenerator;
    private final HttpServletRequest httpServletRequest;

    public UrlServiceImpl(UrlRepository urlRepository, ShortCodeGenerator shortCodeGenerator, HttpServletRequest httpServletRequest) {
        this.urlRepository = urlRepository;
        this.shortCodeGenerator = shortCodeGenerator;
        this.httpServletRequest = httpServletRequest;
    }

    @Override
    @Transactional
    public UrlResponse createShortUrl(UrlRequest request) {
        String shortCode = request.getCustomCode();
        if (shortCode == null || shortCode.isBlank()) {
            shortCode = shortCodeGenerator.generate();
        }

        if (urlRepository.existsByShortCode(shortCode)) {
            throw new IllegalArgumentException("Short code already exists: " + shortCode);
        }

        Url url = new Url();
        url.setOriginalUrl(request.getOriginalUrl());
        url.setShortCode(shortCode);
        url.setClickCount(0L);
        url.setCreatedAt(LocalDateTime.now());

        Url saved = urlRepository.save(url);
        return toResponse(saved);
    }

    @Override
    @Transactional
    public String getOriginalUrl(String shortCode) {
        Url url = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new UrlNotFoundException("URL not found for short code: " + shortCode));
        url.setClickCount(url.getClickCount() + 1);
        urlRepository.save(url);
        return url.getOriginalUrl();
    }

    private UrlResponse toResponse(Url url) {
        UrlResponse response = new UrlResponse();
        response.setId(url.getId());
        response.setOriginalUrl(url.getOriginalUrl());
        response.setShortCode(url.getShortCode());
        response.setShortUrl(buildShortUrl(url.getShortCode()));
        response.setClickCount(url.getClickCount());
        response.setCreatedAt(url.getCreatedAt());
        return response;
    }

    private String buildShortUrl(String shortCode) {
        String scheme = httpServletRequest.getScheme();
        String host = httpServletRequest.getServerName();
        int port = httpServletRequest.getServerPort();
        boolean defaultPort = ("http".equalsIgnoreCase(scheme) && port == 80) || ("https".equalsIgnoreCase(scheme) && port == 443);

        StringBuilder baseUrl = new StringBuilder()
                .append(scheme)
                .append("://")
                .append(host);

        if (!defaultPort) {
            baseUrl.append(":").append(port);
        }

        return baseUrl.append("/api/urls/").append(shortCode).toString();
    }
}
