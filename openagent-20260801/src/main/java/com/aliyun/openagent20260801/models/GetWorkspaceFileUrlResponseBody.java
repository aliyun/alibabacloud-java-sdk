// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class GetWorkspaceFileUrlResponseBody extends TeaModel {
    /**
     * <p>The download link information for the session workspace file.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("data")
    public GetWorkspaceFileUrlResponseBodyData data;

    /**
     * <p>The request ID, which is used to locate and troubleshoot issues.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. A value of true indicates success.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static GetWorkspaceFileUrlResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetWorkspaceFileUrlResponseBody self = new GetWorkspaceFileUrlResponseBody();
        return TeaModel.build(map, self);
    }

    public GetWorkspaceFileUrlResponseBody setData(GetWorkspaceFileUrlResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetWorkspaceFileUrlResponseBodyData getData() {
        return this.data;
    }

    public GetWorkspaceFileUrlResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetWorkspaceFileUrlResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetWorkspaceFileUrlResponseBodyData extends TeaModel {
        /**
         * <p>The temporary HTTPS download URL for the file. You can use an HTTP GET request to download the file content.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com/output/report.md?OSSAccessKeyId=TMP.example&Expires=1767226500&Signature=exampleSig">https://example-bucket.oss-cn-hangzhou.aliyuncs.com/output/report.md?OSSAccessKeyId=TMP.example&amp;Expires=1767226500&amp;Signature=exampleSig</a></p>
         */
        @NameInMap("downloadUrl")
        public String downloadUrl;

        /**
         * <p>The expiration time of the credential or download link, in ISO 8601 format (UTC).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01T00:15:00Z</p>
         */
        @NameInMap("expiresAt")
        public String expiresAt;

        /**
         * <p>The relative path of the file in the workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>output/report.md</p>
         */
        @NameInMap("path")
        public String path;

        public static GetWorkspaceFileUrlResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceFileUrlResponseBodyData self = new GetWorkspaceFileUrlResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceFileUrlResponseBodyData setDownloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
            return this;
        }
        public String getDownloadUrl() {
            return this.downloadUrl;
        }

        public GetWorkspaceFileUrlResponseBodyData setExpiresAt(String expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }
        public String getExpiresAt() {
            return this.expiresAt;
        }

        public GetWorkspaceFileUrlResponseBodyData setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

    }

}
