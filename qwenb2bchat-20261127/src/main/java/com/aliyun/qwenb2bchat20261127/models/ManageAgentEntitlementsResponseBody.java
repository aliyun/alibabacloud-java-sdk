// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261127.models;

import com.aliyun.tea.*;

public class ManageAgentEntitlementsResponseBody extends TeaModel {
    /**
     * <p>The current entitlement edition. A value of <code>NONE</code> indicates that there is no current edition.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>BASIC</p>
     */
    @NameInMap("edition")
    public String edition;

    /**
     * <p>Indicates whether the current entitlement is available.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("effective")
    public Boolean effective;

    /**
     * <p>The error details returned when the request fails, including the error code, message, and request correlation ID.</p>
     */
    @NameInMap("error")
    public ManageAgentEntitlementsResponseBodyError error;

    /**
     * <p>The current entitlement status.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ACTIVE</p>
     */
    @NameInMap("status")
    public String status;

    public static ManageAgentEntitlementsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ManageAgentEntitlementsResponseBody self = new ManageAgentEntitlementsResponseBody();
        return TeaModel.build(map, self);
    }

    public ManageAgentEntitlementsResponseBody setEdition(String edition) {
        this.edition = edition;
        return this;
    }
    public String getEdition() {
        return this.edition;
    }

    public ManageAgentEntitlementsResponseBody setEffective(Boolean effective) {
        this.effective = effective;
        return this;
    }
    public Boolean getEffective() {
        return this.effective;
    }

    public ManageAgentEntitlementsResponseBody setError(ManageAgentEntitlementsResponseBodyError error) {
        this.error = error;
        return this;
    }
    public ManageAgentEntitlementsResponseBodyError getError() {
        return this.error;
    }

    public ManageAgentEntitlementsResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public static class ManageAgentEntitlementsResponseBodyError extends TeaModel {
        /**
         * <p>The error code that can be identified by programs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>INVALID_REQUEST</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>The human-readable error message.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>invalid request</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>The request correlation ID used for troubleshooting.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>entitlement-query-001</p>
         */
        @NameInMap("requestId")
        public String requestId;

        public static ManageAgentEntitlementsResponseBodyError build(java.util.Map<String, ?> map) throws Exception {
            ManageAgentEntitlementsResponseBodyError self = new ManageAgentEntitlementsResponseBodyError();
            return TeaModel.build(map, self);
        }

        public ManageAgentEntitlementsResponseBodyError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public ManageAgentEntitlementsResponseBodyError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public ManageAgentEntitlementsResponseBodyError setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

    }

}
