// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dtsai20260401.models;

import com.aliyun.tea.*;

public class WebSearchResponseBody extends TeaModel {
    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>ErrorMessage Code</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>ErrorMessage Example</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The search query statement returned when the synchronous search is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Spring Boot</p>
     */
    @NameInMap("Query")
    public String query;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A30D0930-xxxx-xxxx-xxxx-C2C661CC8B58</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The list of screenshots of the search engine result pages returned when the synchronous search is successful and IncludeScreenshot is set to true. An empty array is returned if no screenshots are available.</p>
     */
    @NameInMap("SearchPageScreenshots")
    public java.util.List<WebSearchResponseBodySearchPageScreenshots> searchPageScreenshots;

    /**
     * <p>The list of results returned when the synchronous search is successful.</p>
     */
    @NameInMap("SearchResult")
    public java.util.List<WebSearchResponseBodySearchResult> searchResult;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The total number of actual results returned when the synchronous search is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("TotalResults")
    public Integer totalResults;

    public static WebSearchResponseBody build(java.util.Map<String, ?> map) throws Exception {
        WebSearchResponseBody self = new WebSearchResponseBody();
        return TeaModel.build(map, self);
    }

    public WebSearchResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public WebSearchResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public WebSearchResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public WebSearchResponseBody setQuery(String query) {
        this.query = query;
        return this;
    }
    public String getQuery() {
        return this.query;
    }

    public WebSearchResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public WebSearchResponseBody setSearchPageScreenshots(java.util.List<WebSearchResponseBodySearchPageScreenshots> searchPageScreenshots) {
        this.searchPageScreenshots = searchPageScreenshots;
        return this;
    }
    public java.util.List<WebSearchResponseBodySearchPageScreenshots> getSearchPageScreenshots() {
        return this.searchPageScreenshots;
    }

    public WebSearchResponseBody setSearchResult(java.util.List<WebSearchResponseBodySearchResult> searchResult) {
        this.searchResult = searchResult;
        return this;
    }
    public java.util.List<WebSearchResponseBodySearchResult> getSearchResult() {
        return this.searchResult;
    }

    public WebSearchResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public WebSearchResponseBody setTotalResults(Integer totalResults) {
        this.totalResults = totalResults;
        return this;
    }
    public Integer getTotalResults() {
        return this.totalResults;
    }

    public static class WebSearchResponseBodySearchPageScreenshots extends TeaModel {
        /**
         * <p>The Base64 encoding of the original screenshot bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAwMCAO+jZ1sAAAAASUVORK5CYII=</p>
         */
        @NameInMap("DataBase64")
        public String dataBase64;

        /**
         * <p>The error message returned when the screenshot generation for the page fails.</p>
         * 
         * <strong>example:</strong>
         * <p>TargetClosedError</p>
         */
        @NameInMap("Error")
        public String error;

        /**
         * <p>The media type of the screenshot data, such as image/jpeg.</p>
         * 
         * <strong>example:</strong>
         * <p>image/png</p>
         */
        @NameInMap("MimeType")
        public String mimeType;

        /**
         * <p>The starting offset of the search engine result page, starting from 0.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("PageOffset")
        public Integer pageOffset;

        /**
         * <p>The URL of the search engine result page for which the screenshot is generated.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://www.baidu.com/s?wd=DTS">https://www.baidu.com/s?wd=DTS</a></p>
         */
        @NameInMap("PageUrl")
        public String pageUrl;

        /**
         * <p>The list of result URLs on the search result page.</p>
         */
        @NameInMap("ResultUrls")
        public java.util.List<String> resultUrls;

        /**
         * <p>The search engine that generated the result page screenshot.</p>
         * 
         * <strong>example:</strong>
         * <p>baidu</p>
         */
        @NameInMap("SearchEngine")
        public String searchEngine;

        public static WebSearchResponseBodySearchPageScreenshots build(java.util.Map<String, ?> map) throws Exception {
            WebSearchResponseBodySearchPageScreenshots self = new WebSearchResponseBodySearchPageScreenshots();
            return TeaModel.build(map, self);
        }

        public WebSearchResponseBodySearchPageScreenshots setDataBase64(String dataBase64) {
            this.dataBase64 = dataBase64;
            return this;
        }
        public String getDataBase64() {
            return this.dataBase64;
        }

        public WebSearchResponseBodySearchPageScreenshots setError(String error) {
            this.error = error;
            return this;
        }
        public String getError() {
            return this.error;
        }

        public WebSearchResponseBodySearchPageScreenshots setMimeType(String mimeType) {
            this.mimeType = mimeType;
            return this;
        }
        public String getMimeType() {
            return this.mimeType;
        }

        public WebSearchResponseBodySearchPageScreenshots setPageOffset(Integer pageOffset) {
            this.pageOffset = pageOffset;
            return this;
        }
        public Integer getPageOffset() {
            return this.pageOffset;
        }

        public WebSearchResponseBodySearchPageScreenshots setPageUrl(String pageUrl) {
            this.pageUrl = pageUrl;
            return this;
        }
        public String getPageUrl() {
            return this.pageUrl;
        }

        public WebSearchResponseBodySearchPageScreenshots setResultUrls(java.util.List<String> resultUrls) {
            this.resultUrls = resultUrls;
            return this;
        }
        public java.util.List<String> getResultUrls() {
            return this.resultUrls;
        }

        public WebSearchResponseBodySearchPageScreenshots setSearchEngine(String searchEngine) {
            this.searchEngine = searchEngine;
            return this;
        }
        public String getSearchEngine() {
            return this.searchEngine;
        }

    }

    public static class WebSearchResponseBodySearchResult extends TeaModel {
        /**
         * <p>The original URL of the result on the search engine result page, which retains the address before redirection. This parameter is returned when IncludeOriginalUrl is set to true and the search engine provides the URL.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://www.baidu.com/link?url=example">https://www.baidu.com/link?url=example</a></p>
         */
        @NameInMap("OriginalUrl")
        public String originalUrl;

        /**
         * <p>The search engine from which the result is retrieved.</p>
         * 
         * <strong>example:</strong>
         * <p>baidu</p>
         */
        @NameInMap("SearchEngine")
        public String searchEngine;

        /**
         * <p>The URL of the search engine result page that contains the result.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://www.baidu.com/s?wd=DTS">https://www.baidu.com/s?wd=DTS</a></p>
         */
        @NameInMap("SearchEngineUrl")
        public String searchEngineUrl;

        /**
         * <p>The summary of the web page content.</p>
         * 
         * <strong>example:</strong>
         * <p>Spring Boot makes it easy to create stand-alone, production-grade Spring based Applications.</p>
         */
        @NameInMap("Snippet")
        public String snippet;

        /**
         * <p>The title of the web page.</p>
         * 
         * <strong>example:</strong>
         * <p>Spring Boot</p>
         */
        @NameInMap("Title")
        public String title;

        /**
         * <p>The URL of the web page.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://xxx/projects/spring-boot">https://xxx/projects/spring-boot</a></p>
         */
        @NameInMap("Url")
        public String url;

        public static WebSearchResponseBodySearchResult build(java.util.Map<String, ?> map) throws Exception {
            WebSearchResponseBodySearchResult self = new WebSearchResponseBodySearchResult();
            return TeaModel.build(map, self);
        }

        public WebSearchResponseBodySearchResult setOriginalUrl(String originalUrl) {
            this.originalUrl = originalUrl;
            return this;
        }
        public String getOriginalUrl() {
            return this.originalUrl;
        }

        public WebSearchResponseBodySearchResult setSearchEngine(String searchEngine) {
            this.searchEngine = searchEngine;
            return this;
        }
        public String getSearchEngine() {
            return this.searchEngine;
        }

        public WebSearchResponseBodySearchResult setSearchEngineUrl(String searchEngineUrl) {
            this.searchEngineUrl = searchEngineUrl;
            return this;
        }
        public String getSearchEngineUrl() {
            return this.searchEngineUrl;
        }

        public WebSearchResponseBodySearchResult setSnippet(String snippet) {
            this.snippet = snippet;
            return this;
        }
        public String getSnippet() {
            return this.snippet;
        }

        public WebSearchResponseBodySearchResult setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

        public WebSearchResponseBodySearchResult setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

}
