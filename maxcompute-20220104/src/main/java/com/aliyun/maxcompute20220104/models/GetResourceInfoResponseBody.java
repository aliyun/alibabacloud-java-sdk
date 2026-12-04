// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetResourceInfoResponseBody extends TeaModel {
    /**
     * <p>The metadata of the resource.</p>
     */
    @NameInMap("data")
    public GetResourceInfoResponseBodyData data;

    /**
     * <p>The error code returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>ILLEGAL_ARGUMENT</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>projectName cannot be empty</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code returned for an error response. The example indicates a parameter validation failure.</p>
     * 
     * <strong>example:</strong>
     * <p>400</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The ID of the request. You can use the request ID to query request logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetResourceInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetResourceInfoResponseBody self = new GetResourceInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public GetResourceInfoResponseBody setData(GetResourceInfoResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetResourceInfoResponseBodyData getData() {
        return this.data;
    }

    public GetResourceInfoResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetResourceInfoResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetResourceInfoResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetResourceInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetResourceInfoResponseBodyData extends TeaModel {
        /**
         * <p>The comment of the resource.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample function dependency</p>
         */
        @NameInMap("comment")
        public String comment;

        /**
         * <p>The MD5 digest of the file resource content.</p>
         * 
         * <strong>example:</strong>
         * <p>d41d8cd98f00b204e9800998ecf8427e</p>
         */
        @NameInMap("contentMD5")
        public String contentMD5;

        /**
         * <p>The time when the resource was created. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1793520000000</p>
         */
        @NameInMap("creationTime")
        public Long creationTime;

        /**
         * <p>The display name, which consists of the project name, schema name, and resource name.</p>
         * 
         * <strong>example:</strong>
         * <p>EXAMPLE_PROJECT.EXAMPLE_SCHEMA.example.jar</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The time when the resource was last modified. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1793520000000</p>
         */
        @NameInMap("lastModifiedTime")
        public Long lastModifiedTime;

        /**
         * <p>The account identifier of the user who last updated the resource.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("lastUpdator")
        public String lastUpdator;

        /**
         * <p>The name of the resource.</p>
         * 
         * <strong>example:</strong>
         * <p>example.jar</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The account identifier of the object owner.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("owner")
        public String owner;

        /**
         * <p>The name of the schema.</p>
         * 
         * <strong>example:</strong>
         * <p>example_schema</p>
         */
        @NameInMap("schema")
        public String schema;

        /**
         * <p>The size of the resource, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("size")
        public Long size;

        /**
         * <p>The resource type. The example indicates a JAR resource.</p>
         * 
         * <strong>example:</strong>
         * <p>JAR</p>
         */
        @NameInMap("type")
        public String type;

        public static GetResourceInfoResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetResourceInfoResponseBodyData self = new GetResourceInfoResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetResourceInfoResponseBodyData setComment(String comment) {
            this.comment = comment;
            return this;
        }
        public String getComment() {
            return this.comment;
        }

        public GetResourceInfoResponseBodyData setContentMD5(String contentMD5) {
            this.contentMD5 = contentMD5;
            return this;
        }
        public String getContentMD5() {
            return this.contentMD5;
        }

        public GetResourceInfoResponseBodyData setCreationTime(Long creationTime) {
            this.creationTime = creationTime;
            return this;
        }
        public Long getCreationTime() {
            return this.creationTime;
        }

        public GetResourceInfoResponseBodyData setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetResourceInfoResponseBodyData setLastModifiedTime(Long lastModifiedTime) {
            this.lastModifiedTime = lastModifiedTime;
            return this;
        }
        public Long getLastModifiedTime() {
            return this.lastModifiedTime;
        }

        public GetResourceInfoResponseBodyData setLastUpdator(String lastUpdator) {
            this.lastUpdator = lastUpdator;
            return this;
        }
        public String getLastUpdator() {
            return this.lastUpdator;
        }

        public GetResourceInfoResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetResourceInfoResponseBodyData setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetResourceInfoResponseBodyData setSchema(String schema) {
            this.schema = schema;
            return this;
        }
        public String getSchema() {
            return this.schema;
        }

        public GetResourceInfoResponseBodyData setSize(Long size) {
            this.size = size;
            return this;
        }
        public Long getSize() {
            return this.size;
        }

        public GetResourceInfoResponseBodyData setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
