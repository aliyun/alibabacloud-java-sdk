// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetChunkMediaUrlResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. Returns SUCCESS if the request is successful, or the corresponding error code if the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The media download information returned when the request is successful, including the signed download URL, URL expiration time, and MIME type of the media file.</p>
     */
    @NameInMap("data")
    public GetChunkMediaUrlResponseBodyData data;

    /**
     * <p>The HTTP status code of the request. Returns 200 if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The description of the request result. Returns success if the request is successful, or an error message if the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The unique identifier of the request. Provide this ID when you troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A23AD6DE-D1F6-54D7-B3C6-7E0653A61D5C</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the download URL is successfully obtained. A value of true indicates success, and a value of false indicates failure.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static GetChunkMediaUrlResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetChunkMediaUrlResponseBody self = new GetChunkMediaUrlResponseBody();
        return TeaModel.build(map, self);
    }

    public GetChunkMediaUrlResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetChunkMediaUrlResponseBody setData(GetChunkMediaUrlResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetChunkMediaUrlResponseBodyData getData() {
        return this.data;
    }

    public GetChunkMediaUrlResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetChunkMediaUrlResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetChunkMediaUrlResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetChunkMediaUrlResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetChunkMediaUrlResponseBodyData extends TeaModel {
        /**
         * <p>The MIME type of the downloaded file. The value is image/png for images and representative video frames, audio/mp4 for audio clips, and video/mp4 for video clips.</p>
         * 
         * <strong>example:</strong>
         * <p>image/png</p>
         */
        @NameInMap("contentType")
        public String contentType;

        /**
         * <p>The expiration time of the download URL in RFC 3339 format. The trailing Z indicates the UTC time zone. The URL is valid for up to 15 minutes from the time it is signed. After the URL expires, call this operation again with a valid mediaToken.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-16T02:15:00Z</p>
         */
        @NameInMap("expiresAt")
        public String expiresAt;

        /**
         * <p>The temporary signed URL of the media file. Send an HTTPS GET request by using the full URL and retain all signature parameters. The bandwidth limit for each download connection is 1 MB/s. Do not publicly share or persistently store this URL.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/media/frame.png?x-oss-signature=">https://example.com/media/frame.png?x-oss-signature=</a>****</p>
         */
        @NameInMap("mediaUrl")
        public String mediaUrl;

        public static GetChunkMediaUrlResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetChunkMediaUrlResponseBodyData self = new GetChunkMediaUrlResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetChunkMediaUrlResponseBodyData setContentType(String contentType) {
            this.contentType = contentType;
            return this;
        }
        public String getContentType() {
            return this.contentType;
        }

        public GetChunkMediaUrlResponseBodyData setExpiresAt(String expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }
        public String getExpiresAt() {
            return this.expiresAt;
        }

        public GetChunkMediaUrlResponseBodyData setMediaUrl(String mediaUrl) {
            this.mediaUrl = mediaUrl;
            return this;
        }
        public String getMediaUrl() {
            return this.mediaUrl;
        }

    }

}
