// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class GenerateAppInstanceShareUrlForPartnerResponseBody extends TeaModel {
    /**
     * <p>The build status, original publish order ID, and conditionally returned share result of the PC share preview.</p>
     */
    @NameInMap("Module")
    public GenerateAppInstanceShareUrlForPartnerResponseBodyModule module;

    /**
     * <p>The unique identifier of the current OpenAPI request, which is used to troubleshoot the call result.</p>
     * 
     * <strong>example:</strong>
     * <p>4F795B1E-6214-4B2F-8D98-308C1CD0A6DA</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GenerateAppInstanceShareUrlForPartnerResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GenerateAppInstanceShareUrlForPartnerResponseBody self = new GenerateAppInstanceShareUrlForPartnerResponseBody();
        return TeaModel.build(map, self);
    }

    public GenerateAppInstanceShareUrlForPartnerResponseBody setModule(GenerateAppInstanceShareUrlForPartnerResponseBodyModule module) {
        this.module = module;
        return this;
    }
    public GenerateAppInstanceShareUrlForPartnerResponseBodyModule getModule() {
        return this.module;
    }

    public GenerateAppInstanceShareUrlForPartnerResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GenerateAppInstanceShareUrlForPartnerResponseBodyModule extends TeaModel {
        /**
         * <p>Returned only when the status is READY. The expiration time of the share URL, which is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1797436800000</p>
         */
        @NameInMap("ExpireTime")
        public Long expireTime;

        /**
         * <p>The build failure description returned when the status is FAILED. You can use this description to provide feedback to the customer about the failure.</p>
         * 
         * <strong>example:</strong>
         * <p>The current preview build failed. Generate the share preview again</p>
         */
        @NameInMap("FailureReason")
        public String failureReason;

        /**
         * <p>The publish order ID of the current PC preview. Use this ID and the BizId of the same site to continue querying during the build process.</p>
         * 
         * <strong>example:</strong>
         * <p>801234567890123456</p>
         */
        @NameInMap("PublishOrderId")
        public Long publishOrderId;

        /**
         * <p>Returned only when the status is READY. The complete PC build preview URL that contains the access token. Protect the access URL and token, and do not write them to logs.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://preview.example.com/build/801234567890123456?token=demo-only">https://preview.example.com/build/801234567890123456?token=demo-only</a></p>
         */
        @NameInMap("ShareUrl")
        public String shareUrl;

        /**
         * <p>The build status. PUBLISHING indicates that the build is still in progress and you should continue to query by using the original ID. READY indicates that the preview is ready to be shared. FAILED indicates that the current build failed and you can read FailureReason for details.</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>Returned only when the status is READY. The temporary share short URL that points to the same build preview.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://share.example.com/p/7qQ92mn">https://share.example.com/p/7qQ92mn</a></p>
         */
        @NameInMap("TempShortUrl")
        public String tempShortUrl;

        public static GenerateAppInstanceShareUrlForPartnerResponseBodyModule build(java.util.Map<String, ?> map) throws Exception {
            GenerateAppInstanceShareUrlForPartnerResponseBodyModule self = new GenerateAppInstanceShareUrlForPartnerResponseBodyModule();
            return TeaModel.build(map, self);
        }

        public GenerateAppInstanceShareUrlForPartnerResponseBodyModule setExpireTime(Long expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public Long getExpireTime() {
            return this.expireTime;
        }

        public GenerateAppInstanceShareUrlForPartnerResponseBodyModule setFailureReason(String failureReason) {
            this.failureReason = failureReason;
            return this;
        }
        public String getFailureReason() {
            return this.failureReason;
        }

        public GenerateAppInstanceShareUrlForPartnerResponseBodyModule setPublishOrderId(Long publishOrderId) {
            this.publishOrderId = publishOrderId;
            return this;
        }
        public Long getPublishOrderId() {
            return this.publishOrderId;
        }

        public GenerateAppInstanceShareUrlForPartnerResponseBodyModule setShareUrl(String shareUrl) {
            this.shareUrl = shareUrl;
            return this;
        }
        public String getShareUrl() {
            return this.shareUrl;
        }

        public GenerateAppInstanceShareUrlForPartnerResponseBodyModule setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GenerateAppInstanceShareUrlForPartnerResponseBodyModule setTempShortUrl(String tempShortUrl) {
            this.tempShortUrl = tempShortUrl;
            return this;
        }
        public String getTempShortUrl() {
            return this.tempShortUrl;
        }

    }

}
