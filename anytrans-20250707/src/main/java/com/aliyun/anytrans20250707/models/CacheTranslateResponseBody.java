// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.anytrans20250707.models;

import com.aliyun.tea.*;

public class CacheTranslateResponseBody extends TeaModel {
    @NameInMap("code")
    public String code;

    @NameInMap("data")
    public CacheTranslateResponseBodyData data;

    @NameInMap("httpStatusCode")
    public String httpStatusCode;

    @NameInMap("message")
    public String message;

    @NameInMap("requestId")
    public String requestId;

    @NameInMap("success")
    public String success;

    public static CacheTranslateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CacheTranslateResponseBody self = new CacheTranslateResponseBody();
        return TeaModel.build(map, self);
    }

    public CacheTranslateResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CacheTranslateResponseBody setData(CacheTranslateResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CacheTranslateResponseBodyData getData() {
        return this.data;
    }

    public CacheTranslateResponseBody setHttpStatusCode(String httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public String getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public CacheTranslateResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CacheTranslateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CacheTranslateResponseBody setSuccess(String success) {
        this.success = success;
        return this;
    }
    public String getSuccess() {
        return this.success;
    }

    public static class CacheTranslateResponseBodyData extends TeaModel {
        @NameInMap("hit")
        public Boolean hit;

        @NameInMap("targetText")
        public String targetText;

        @NameInMap("updated")
        public Boolean updated;

        public static CacheTranslateResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CacheTranslateResponseBodyData self = new CacheTranslateResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CacheTranslateResponseBodyData setHit(Boolean hit) {
            this.hit = hit;
            return this;
        }
        public Boolean getHit() {
            return this.hit;
        }

        public CacheTranslateResponseBodyData setTargetText(String targetText) {
            this.targetText = targetText;
            return this;
        }
        public String getTargetText() {
            return this.targetText;
        }

        public CacheTranslateResponseBodyData setUpdated(Boolean updated) {
            this.updated = updated;
            return this;
        }
        public Boolean getUpdated() {
            return this.updated;
        }

    }

}
