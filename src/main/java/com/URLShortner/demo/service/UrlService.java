package com.URLShortner.demo.service;

import com.URLShortner.demo.dto.UrlRequest;
import com.URLShortner.demo.dto.UrlResponse;

public interface UrlService {

    UrlResponse createShortUrl(UrlRequest request);

    String getOriginalUrl(String shortCode);
}
