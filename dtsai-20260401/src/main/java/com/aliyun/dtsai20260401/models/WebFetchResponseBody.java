// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dtsai20260401.models;

import com.aliyun.tea.*;

public class WebFetchResponseBody extends TeaModel {
    /**
     * <p>The content of the web page.</p>
     * 
     * <strong>example:</strong>
     * <p>Spring Boot makes it easy to create stand-alone, production-grade Spring based Applications.</p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <p>The actual output format. Valid values:</p>
     * <ul>
     * <li><p><strong>markdown</strong>: Markdown format</p>
     * </li>
     * <li><p><strong>html</strong>: HTML format</p>
     * </li>
     * <li><p><strong>text</strong>: plain text format</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>markdown</p>
     */
    @NameInMap("ContentFormat")
    public String contentFormat;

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
     * <p>The Base64-encoded string of the original image. This parameter is returned when the input URL points to an image.</p>
     * 
     * <strong>example:</strong>
     * <p>iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAwMCAO+jZ1sAAAAASUVORK5CYII=</p>
     */
    @NameInMap("ImageBase64")
    public String imageBase64;

    /**
     * <p>The media type of the original image, such as image/png or image/jpeg.</p>
     * 
     * <strong>example:</strong>
     * <p>image/png</p>
     */
    @NameInMap("ImageContentType")
    public String imageContentType;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A30D0930-xxxx-xxxx-xxxx-C2C661CC8B58</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The Base64-encoded string of the web page screenshot.</p>
     * 
     * <strong>example:</strong>
     * <p>iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAwMCAO+jZ1sAAAAASUVORK5CYII=</p>
     */
    @NameInMap("ScreenshotBase64")
    public String screenshotBase64;

    /**
     * <p>The media type of the web page screenshot, such as image/jpeg.</p>
     * 
     * <strong>example:</strong>
     * <p>image/jpeg</p>
     */
    @NameInMap("ScreenshotContentType")
    public String screenshotContentType;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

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
     * <p><a href="https://xxxx/projects/spring-boot">https://xxxx/projects/spring-boot</a></p>
     */
    @NameInMap("Url")
    public String url;

    /**
     * <p>The URL classification result. Valid values:</p>
     * <ul>
     * <li><strong>static_html</strong>: static HTML page</li>
     * <li><strong>dynamic_js</strong>: SPA page that requires JavaScript rendering</li>
     * <li><strong>audio</strong>: audio file</li>
     * <li><strong>video</strong>: video file</li>
     * <li><strong>document</strong>: document file, such as PDF, Word, PPT, or Excel</li>
     * <li><strong>unknown</strong>: unrecognized</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>static_html</p>
     */
    @NameInMap("UrlType")
    public String urlType;

    public static WebFetchResponseBody build(java.util.Map<String, ?> map) throws Exception {
        WebFetchResponseBody self = new WebFetchResponseBody();
        return TeaModel.build(map, self);
    }

    public WebFetchResponseBody setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public WebFetchResponseBody setContentFormat(String contentFormat) {
        this.contentFormat = contentFormat;
        return this;
    }
    public String getContentFormat() {
        return this.contentFormat;
    }

    public WebFetchResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public WebFetchResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public WebFetchResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public WebFetchResponseBody setImageBase64(String imageBase64) {
        this.imageBase64 = imageBase64;
        return this;
    }
    public String getImageBase64() {
        return this.imageBase64;
    }

    public WebFetchResponseBody setImageContentType(String imageContentType) {
        this.imageContentType = imageContentType;
        return this;
    }
    public String getImageContentType() {
        return this.imageContentType;
    }

    public WebFetchResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public WebFetchResponseBody setScreenshotBase64(String screenshotBase64) {
        this.screenshotBase64 = screenshotBase64;
        return this;
    }
    public String getScreenshotBase64() {
        return this.screenshotBase64;
    }

    public WebFetchResponseBody setScreenshotContentType(String screenshotContentType) {
        this.screenshotContentType = screenshotContentType;
        return this;
    }
    public String getScreenshotContentType() {
        return this.screenshotContentType;
    }

    public WebFetchResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public WebFetchResponseBody setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

    public WebFetchResponseBody setUrl(String url) {
        this.url = url;
        return this;
    }
    public String getUrl() {
        return this.url;
    }

    public WebFetchResponseBody setUrlType(String urlType) {
        this.urlType = urlType;
        return this;
    }
    public String getUrlType() {
        return this.urlType;
    }

}
