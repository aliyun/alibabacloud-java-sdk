// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetObjectVersionsResponseBody extends TeaModel {
    /**
     * <p>The error code. A value of OK indicates that the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The version list.</p>
     */
    @NameInMap("Data")
    public java.util.List<GetObjectVersionsResponseBodyData> data;

    /**
     * <p>The HTTP status code returned by the backend.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetObjectVersionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetObjectVersionsResponseBody self = new GetObjectVersionsResponseBody();
        return TeaModel.build(map, self);
    }

    public GetObjectVersionsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetObjectVersionsResponseBody setData(java.util.List<GetObjectVersionsResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<GetObjectVersionsResponseBodyData> getData() {
        return this.data;
    }

    public GetObjectVersionsResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetObjectVersionsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetObjectVersionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetObjectVersionsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetObjectVersionsResponseBodyData extends TeaModel {
        /**
         * <p>The version comment.</p>
         * 
         * <strong>example:</strong>
         * <p>Supplement payment criteria</p>
         */
        @NameInMap("Comment")
        public String comment;

        /**
         * <p>Indicates whether the version is published.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ExistPublished")
        public Boolean existPublished;

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-18 10:00:00</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The last modification time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-18 10:15:00</p>
         */
        @NameInMap("GmtModified")
        public String gmtModified;

        /**
         * <p>The version record ID.</p>
         * 
         * <strong>example:</strong>
         * <p>902</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The ID of the object to which the version belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>223528</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The object type.</p>
         * 
         * <strong>example:</strong>
         * <p>ATOM_INDEX</p>
         */
        @NameInMap("OneDataType")
        public String oneDataType;

        /**
         * <p>The ID of the tenant to which the object belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("TenantId")
        public Long tenantId;

        /**
         * <p>The ID of the version operator.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("UserId")
        public String userId;

        /**
         * <p>The name of the version operator.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("UserName")
        public String userName;

        /**
         * <p>The object version number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Version")
        public String version;

        public static GetObjectVersionsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetObjectVersionsResponseBodyData self = new GetObjectVersionsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetObjectVersionsResponseBodyData setComment(String comment) {
            this.comment = comment;
            return this;
        }
        public String getComment() {
            return this.comment;
        }

        public GetObjectVersionsResponseBodyData setExistPublished(Boolean existPublished) {
            this.existPublished = existPublished;
            return this;
        }
        public Boolean getExistPublished() {
            return this.existPublished;
        }

        public GetObjectVersionsResponseBodyData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetObjectVersionsResponseBodyData setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetObjectVersionsResponseBodyData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetObjectVersionsResponseBodyData setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public GetObjectVersionsResponseBodyData setOneDataType(String oneDataType) {
            this.oneDataType = oneDataType;
            return this;
        }
        public String getOneDataType() {
            return this.oneDataType;
        }

        public GetObjectVersionsResponseBodyData setTenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public Long getTenantId() {
            return this.tenantId;
        }

        public GetObjectVersionsResponseBodyData setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

        public GetObjectVersionsResponseBodyData setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

        public GetObjectVersionsResponseBodyData setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

}
