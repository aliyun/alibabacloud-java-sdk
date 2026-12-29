// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.realtranslationagent20260622.models;

import com.aliyun.tea.*;

public class GetTranslatedFileUrlResponseBody extends TeaModel {
    /**
     * <p>The return code.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The business data.</p>
     */
    @NameInMap("Data")
    public GetTranslatedFileUrlResponseBodyData data;

    /**
     * <p>The return message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>18D108E8-9625-5A26-BF0C-23EA0A2646B3</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetTranslatedFileUrlResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetTranslatedFileUrlResponseBody self = new GetTranslatedFileUrlResponseBody();
        return TeaModel.build(map, self);
    }

    public GetTranslatedFileUrlResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetTranslatedFileUrlResponseBody setData(GetTranslatedFileUrlResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetTranslatedFileUrlResponseBodyData getData() {
        return this.data;
    }

    public GetTranslatedFileUrlResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetTranslatedFileUrlResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetTranslatedFileUrlResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetTranslatedFileUrlResponseBodyData extends TeaModel {
        /**
         * <p>The file download URL.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://gtm-translate-service-prod.oss-cn-zhangjiakou.aliyuncs.com/translations/replaced/a_file_992736840.pptx?Expires=1782738716&OSSAccessKeyId=STS.NZm6TgFWU2sgpBxs2UD154B9w&Signature=uPORIIsYjiwRFzoyNUN8Htnwdfc%3D&security-token=CAIS3gJ1q6Ft5B2yfSjIr5nYfe7Tq4h0hbGMcmTJlzIASL4Z24eSlTz2IHhMf3FtAuwft%2FU0mWFW7foSlrp6SJtIXleCZtF94oxN9h2gb4fb4woBanWd08%2FLI3OaLjKm9u2wCryLYbGwU%2FOpbE%2B%2B5U0X6LDmdDKkckW4OJmS8%2FBOZcgWWQ%2FKBlgvRq0hRG1YpdQdKGHaONu0LxfumRCwNkdzvRdmgm4NgsbWgO%2Fks0OC1ACnmrdM%2FdupesL0MPMBZskvD42Hu8VtbbfE3SJq7BxHybx7lqQs%2B02c5onGWwQKv0zfYrGJo4M0cF9jLqcmHutYtvH6jvlxpuGWjInt1RdGMKRHXj7YAZy63dDYCHRtm2ect12R0R3spTPvXvGd22tMCfkrqw7Ahz2PACvRGM5dh0AbW042tZHwaHNHYcJrPu9YH1QLobvGc7TkCSYBIdG7lRJ8EPtayyu0U3F2gASJGhqAATkIHCzHZWyr%2F8WJFcinsIxuI8iYoH3pOTZ2HJgDW38Zbu0NqMZmH%2BbRahVPiN7s4ckYmF50hCbgXt%2BdD9R6jB%2BkNufrVtN%2FAVgRMLOeEn2FZF0CCLlyjaIqq8QIxaPpDSLxpV6wZSh5enenoKm%2B1wunWRdd0gwG03k%2F4RCcDbb%2FIAA%3D">https://gtm-translate-service-prod.oss-cn-zhangjiakou.aliyuncs.com/translations/replaced/a_file_992736840.pptx?Expires=1782738716&amp;OSSAccessKeyId=STS.NZm6TgFWU2sgpBxs2UD154B9w&amp;Signature=uPORIIsYjiwRFzoyNUN8Htnwdfc%3D&amp;security-token=CAIS3gJ1q6Ft5B2yfSjIr5nYfe7Tq4h0hbGMcmTJlzIASL4Z24eSlTz2IHhMf3FtAuwft%2FU0mWFW7foSlrp6SJtIXleCZtF94oxN9h2gb4fb4woBanWd08%2FLI3OaLjKm9u2wCryLYbGwU%2FOpbE%2B%2B5U0X6LDmdDKkckW4OJmS8%2FBOZcgWWQ%2FKBlgvRq0hRG1YpdQdKGHaONu0LxfumRCwNkdzvRdmgm4NgsbWgO%2Fks0OC1ACnmrdM%2FdupesL0MPMBZskvD42Hu8VtbbfE3SJq7BxHybx7lqQs%2B02c5onGWwQKv0zfYrGJo4M0cF9jLqcmHutYtvH6jvlxpuGWjInt1RdGMKRHXj7YAZy63dDYCHRtm2ect12R0R3spTPvXvGd22tMCfkrqw7Ahz2PACvRGM5dh0AbW042tZHwaHNHYcJrPu9YH1QLobvGc7TkCSYBIdG7lRJ8EPtayyu0U3F2gASJGhqAATkIHCzHZWyr%2F8WJFcinsIxuI8iYoH3pOTZ2HJgDW38Zbu0NqMZmH%2BbRahVPiN7s4ckYmF50hCbgXt%2BdD9R6jB%2BkNufrVtN%2FAVgRMLOeEn2FZF0CCLlyjaIqq8QIxaPpDSLxpV6wZSh5enenoKm%2B1wunWRdd0gwG03k%2F4RCcDbb%2FIAA%3D</a></p>
         */
        @NameInMap("DownloadUrl")
        public String downloadUrl;

        /**
         * <p>The expiration time. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1774147442</p>
         */
        @NameInMap("ExpireTime")
        public Long expireTime;

        /**
         * <p>The name of the file.</p>
         * 
         * <strong>example:</strong>
         * <p>translated_a_file.pptx</p>
         */
        @NameInMap("FileName")
        public String fileName;

        /**
         * <p>The ASS file name.</p>
         * 
         * <strong>example:</strong>
         * <p>source (16).ass</p>
         */
        @NameInMap("SubtitleAssFileName")
        public String subtitleAssFileName;

        /**
         * <p>The ASS download URL.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://gtm-translate-service-pre.oss-cn-zhangjiakou.aliyuncs.com/video-translate/subtitle/vt-51870/final.ass?Expires=1798536698&OSSAccessKeyId=STS.jq4DD8Z67V6VgPgHXU3duaCZP&Signature=9IBfMv5Qa09uwTtGGMJWixsUBD0%3D&response-content-disposition=attachment%3B%20filename%3D%22%3D%3FUTF-8%3FQ%3Fsource_%2816%29.ass%3F%3D%22%3B%20filename%2A%3DUTF-8%27%27source%2520%252816%2529.ass&security-token=CAIS4AJ1q6Ft5B2yfSjIi7KBD%2F6Mt%2BkW4fS9ZXbWrFgAP%2BtZjobxsjz2IHhMf3FtAuwft%2FU0mWFW7foSlrp6SJtIXleCZtF94oxN9h2gb4fb43IaZUDA1M%2FLI3OaLjKm9u2wCryLYbGwU%2FOpbE%2B%2B5U0X6LDmdDKkckW4OJmS8%2FBOZcgWWQ%2FKBlgvRq0hRG1YpdQdKGHaONu0LxfumRCwNkdzvRdmgm4NgsbWgO%2Fks0OC1ACnmrdM%2FdupesL0MPMBZskvD42Hu8VtbbfE3SJq7BxHybx7lqQs%2B02c5onGWwQKv0zfYrGJo4M0cF9jLqcmHutYtvH6jvlxpuGWjInt1RdGMKRHXj7YAZy63dDYCHRtm2ect12R0R3upTPvXvGd22tMCfnLKtSLbj%2FAUkhq%2FxoRZDvsOJGp8k7co%2FvTJGN9OGj%2FMHO0DrgBNCNbzrF2rmTzOlx7RXREhChzX0JSE8q%2BGsduGoABDVEFSVpy9q1767pcyiwTgM%2FAnr34kF%2FJgKs0YHBXX%2BK%2F4Pmp7ETg1kx0ctlN%2FTfkDON9qJpslG88aDodJ8UG0vAavX0jMac15lyc9PRXX3ejYTPl%2Fn2Q3C6wDkf6f68Sbui3ruCPLy%2FbK3ZZmWHi1hbXCWGNWg%2FHq1ZOa%2BzUclUgAA%3D%3D">https://gtm-translate-service-pre.oss-cn-zhangjiakou.aliyuncs.com/video-translate/subtitle/vt-51870/final.ass?Expires=1798536698&amp;OSSAccessKeyId=STS.jq4DD8Z67V6VgPgHXU3duaCZP&amp;Signature=9IBfMv5Qa09uwTtGGMJWixsUBD0%3D&amp;response-content-disposition=attachment%3B%20filename%3D%22%3D%3FUTF-8%3FQ%3Fsource_%2816%29.ass%3F%3D%22%3B%20filename%2A%3DUTF-8%27%27source%2520%252816%2529.ass&amp;security-token=CAIS4AJ1q6Ft5B2yfSjIi7KBD%2F6Mt%2BkW4fS9ZXbWrFgAP%2BtZjobxsjz2IHhMf3FtAuwft%2FU0mWFW7foSlrp6SJtIXleCZtF94oxN9h2gb4fb43IaZUDA1M%2FLI3OaLjKm9u2wCryLYbGwU%2FOpbE%2B%2B5U0X6LDmdDKkckW4OJmS8%2FBOZcgWWQ%2FKBlgvRq0hRG1YpdQdKGHaONu0LxfumRCwNkdzvRdmgm4NgsbWgO%2Fks0OC1ACnmrdM%2FdupesL0MPMBZskvD42Hu8VtbbfE3SJq7BxHybx7lqQs%2B02c5onGWwQKv0zfYrGJo4M0cF9jLqcmHutYtvH6jvlxpuGWjInt1RdGMKRHXj7YAZy63dDYCHRtm2ect12R0R3upTPvXvGd22tMCfnLKtSLbj%2FAUkhq%2FxoRZDvsOJGp8k7co%2FvTJGN9OGj%2FMHO0DrgBNCNbzrF2rmTzOlx7RXREhChzX0JSE8q%2BGsduGoABDVEFSVpy9q1767pcyiwTgM%2FAnr34kF%2FJgKs0YHBXX%2BK%2F4Pmp7ETg1kx0ctlN%2FTfkDON9qJpslG88aDodJ8UG0vAavX0jMac15lyc9PRXX3ejYTPl%2Fn2Q3C6wDkf6f68Sbui3ruCPLy%2FbK3ZZmWHi1hbXCWGNWg%2FHq1ZOa%2BzUclUgAA%3D%3D</a></p>
         */
        @NameInMap("SubtitleAssUrl")
        public String subtitleAssUrl;

        /**
         * <p>The SRT file name.</p>
         * 
         * <strong>example:</strong>
         * <p>source (16).srt</p>
         */
        @NameInMap("SubtitleSrtFileName")
        public String subtitleSrtFileName;

        /**
         * <p>The SRT download URL.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://gtm-translate-service-pre.oss-cn-zhangjiakou.aliyuncs.com/video-translate/subtitle/vt-51870/final.srt?Expires=1798536698&OSSAccessKeyId=STS.jq4DD8Z67V6VgPgHXU3duaCZP&Signature=ZFT%2BfM4%2Be0RVAgdHMqD4LStbFG0%3D&response-content-disposition=attachment%3B%20filename%3D%22%3D%3FUTF-8%3FQ%3Fsource_%2816%29.srt%3F%3D%22%3B%20filename%2A%3DUTF-8%27%27source%2520%252816%2529.srt&security-token=CAIS4AJ1q6Ft5B2yfSjIi7KBD%2F6Mt%2BkW4fS9ZXbWrFgAP%2BtZjobxsjz2IHhMf3FtAuwft%2FU0mWFW7foSlrp6SJtIXleCZtF94oxN9h2gb4fb43IaZUDA1M%2FLI3OaLjKm9u2wCryLYbGwU%2FOpbE%2B%2B5U0X6LDmdDKkckW4OJmS8%2FBOZcgWWQ%2FKBlgvRq0hRG1YpdQdKGHaONu0LxfumRCwNkdzvRdmgm4NgsbWgO%2Fks0OC1ACnmrdM%2FdupesL0MPMBZskvD42Hu8VtbbfE3SJq7BxHybx7lqQs%2B02c5onGWwQKv0zfYrGJo4M0cF9jLqcmHutYtvH6jvlxpuGWjInt1RdGMKRHXj7YAZy63dDYCHRtm2ect12R0R3upTPvXvGd22tMCfnLKtSLbj%2FAUkhq%2FxoRZDvsOJGp8k7co%2FvTJGN9OGj%2FMHO0DrgBNCNbzrF2rmTzOlx7RXREhChzX0JSE8q%2BGsduGoABDVEFSVpy9q1767pcyiwTgM%2FAnr34kF%2FJgKs0YHBXX%2BK%2F4Pmp7ETg1kx0ctlN%2FTfkDON9qJpslG88aDodJ8UG0vAavX0jMac15lyc9PRXX3ejYTPl%2Fn2Q3C6wDkf6f68Sbui3ruCPLy%2FbK3ZZmWHi1hbXCWGNWg%2FHq1ZOa%2BzUclUgAA%3D%3D">https://gtm-translate-service-pre.oss-cn-zhangjiakou.aliyuncs.com/video-translate/subtitle/vt-51870/final.srt?Expires=1798536698&amp;OSSAccessKeyId=STS.jq4DD8Z67V6VgPgHXU3duaCZP&amp;Signature=ZFT%2BfM4%2Be0RVAgdHMqD4LStbFG0%3D&amp;response-content-disposition=attachment%3B%20filename%3D%22%3D%3FUTF-8%3FQ%3Fsource_%2816%29.srt%3F%3D%22%3B%20filename%2A%3DUTF-8%27%27source%2520%252816%2529.srt&amp;security-token=CAIS4AJ1q6Ft5B2yfSjIi7KBD%2F6Mt%2BkW4fS9ZXbWrFgAP%2BtZjobxsjz2IHhMf3FtAuwft%2FU0mWFW7foSlrp6SJtIXleCZtF94oxN9h2gb4fb43IaZUDA1M%2FLI3OaLjKm9u2wCryLYbGwU%2FOpbE%2B%2B5U0X6LDmdDKkckW4OJmS8%2FBOZcgWWQ%2FKBlgvRq0hRG1YpdQdKGHaONu0LxfumRCwNkdzvRdmgm4NgsbWgO%2Fks0OC1ACnmrdM%2FdupesL0MPMBZskvD42Hu8VtbbfE3SJq7BxHybx7lqQs%2B02c5onGWwQKv0zfYrGJo4M0cF9jLqcmHutYtvH6jvlxpuGWjInt1RdGMKRHXj7YAZy63dDYCHRtm2ect12R0R3upTPvXvGd22tMCfnLKtSLbj%2FAUkhq%2FxoRZDvsOJGp8k7co%2FvTJGN9OGj%2FMHO0DrgBNCNbzrF2rmTzOlx7RXREhChzX0JSE8q%2BGsduGoABDVEFSVpy9q1767pcyiwTgM%2FAnr34kF%2FJgKs0YHBXX%2BK%2F4Pmp7ETg1kx0ctlN%2FTfkDON9qJpslG88aDodJ8UG0vAavX0jMac15lyc9PRXX3ejYTPl%2Fn2Q3C6wDkf6f68Sbui3ruCPLy%2FbK3ZZmWHi1hbXCWGNWg%2FHq1ZOa%2BzUclUgAA%3D%3D</a></p>
         */
        @NameInMap("SubtitleSrtUrl")
        public String subtitleSrtUrl;

        /**
         * <p>Indicates whether credits need to be topped up. A value of true indicates that the balance is insufficient during freezing. A value of false indicates that the download URL of the translated file is successfully obtained.</p>
         */
        @NameInMap("TopUpRequired")
        public Boolean topUpRequired;

        public static GetTranslatedFileUrlResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetTranslatedFileUrlResponseBodyData self = new GetTranslatedFileUrlResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetTranslatedFileUrlResponseBodyData setDownloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
            return this;
        }
        public String getDownloadUrl() {
            return this.downloadUrl;
        }

        public GetTranslatedFileUrlResponseBodyData setExpireTime(Long expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public Long getExpireTime() {
            return this.expireTime;
        }

        public GetTranslatedFileUrlResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public GetTranslatedFileUrlResponseBodyData setSubtitleAssFileName(String subtitleAssFileName) {
            this.subtitleAssFileName = subtitleAssFileName;
            return this;
        }
        public String getSubtitleAssFileName() {
            return this.subtitleAssFileName;
        }

        public GetTranslatedFileUrlResponseBodyData setSubtitleAssUrl(String subtitleAssUrl) {
            this.subtitleAssUrl = subtitleAssUrl;
            return this;
        }
        public String getSubtitleAssUrl() {
            return this.subtitleAssUrl;
        }

        public GetTranslatedFileUrlResponseBodyData setSubtitleSrtFileName(String subtitleSrtFileName) {
            this.subtitleSrtFileName = subtitleSrtFileName;
            return this;
        }
        public String getSubtitleSrtFileName() {
            return this.subtitleSrtFileName;
        }

        public GetTranslatedFileUrlResponseBodyData setSubtitleSrtUrl(String subtitleSrtUrl) {
            this.subtitleSrtUrl = subtitleSrtUrl;
            return this;
        }
        public String getSubtitleSrtUrl() {
            return this.subtitleSrtUrl;
        }

        public GetTranslatedFileUrlResponseBodyData setTopUpRequired(Boolean topUpRequired) {
            this.topUpRequired = topUpRequired;
            return this;
        }
        public Boolean getTopUpRequired() {
            return this.topUpRequired;
        }

    }

}
