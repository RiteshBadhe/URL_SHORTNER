const form = document.getElementById('shortenForm');
const originalUrlInput = document.getElementById('originalUrl');
const customCodeInput = document.getElementById('customCode');
const statusEl = document.getElementById('status');
const resultEl = document.getElementById('result');
const shortUrlEl = document.getElementById('shortUrl');
const shortCodeEl = document.getElementById('shortCode');
const savedOriginalUrlEl = document.getElementById('savedOriginalUrl');
const copyButton = document.getElementById('copyButton');

function setStatus(message, type) {
    statusEl.textContent = message;
    statusEl.className = `status ${type || ''}`.trim();
}

function toggleLoading(isLoading) {
    const submitButton = form.querySelector('button[type="submit"]');
    submitButton.disabled = isLoading;
    submitButton.textContent = isLoading ? 'Creating...' : 'Create short URL';
}

function buildPayload() {
    const payload = {
        originalUrl: originalUrlInput.value.trim()
    };

    const customCode = customCodeInput.value.trim();
    if (customCode) {
        payload.customCode = customCode;
    }

    return payload;
}

form.addEventListener('submit', async (event) => {
    event.preventDefault();
    setStatus('', '');
    resultEl.classList.add('hidden');
    toggleLoading(true);

    try {
        const response = await fetch('/api/urls', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(buildPayload())
        });

        const data = await response.json();

        if (!response.ok) {
            const message = data.message || data.error || 'Could not create short URL.';
            throw new Error(message);
        }

        shortUrlEl.textContent = data.shortUrl;
        shortUrlEl.href = data.shortUrl;
        shortCodeEl.textContent = data.shortCode;
        savedOriginalUrlEl.textContent = data.originalUrl;
        resultEl.classList.remove('hidden');
        setStatus('Short URL created successfully.', 'success');
    } catch (error) {
        setStatus(error.message, 'error');
    } finally {
        toggleLoading(false);
    }
});

copyButton.addEventListener('click', async () => {
    const value = shortUrlEl.textContent || shortUrlEl.href;
    if (!value) {
        return;
    }

    try {
        await navigator.clipboard.writeText(value);
        setStatus('Short URL copied to clipboard.', 'success');
    } catch {
        setStatus('Copy failed. Please copy the link manually.', 'error');
    }
});
