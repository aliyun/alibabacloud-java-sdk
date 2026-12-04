// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetFunctionInfoResponseBody extends TeaModel {
    /**
     * <p>The metadata of the objective function.</p>
     */
    @NameInMap("data")
    public GetFunctionInfoResponseBodyData data;

    /**
     * <p>The request ID of the call. You can use this ID to query request logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetFunctionInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetFunctionInfoResponseBody self = new GetFunctionInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public GetFunctionInfoResponseBody setData(GetFunctionInfoResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetFunctionInfoResponseBodyData getData() {
        return this.data;
    }

    public GetFunctionInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetFunctionInfoResponseBodyData extends TeaModel {
        /**
         * <p>The class path that implements the function.</p>
         * 
         * <strong>example:</strong>
         * <p>com.example.udf.ExampleFunction</p>
         */
        @NameInMap("class")
        public String _class;

        /**
         * <p>The creation time of the function. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1793520000000</p>
         */
        @NameInMap("creationTime")
        public Long creationTime;

        /**
         * <p>The display name that consists of the project, schema, and function name.</p>
         * 
         * <strong>example:</strong>
         * <p>EXAMPLE_PROJECT.EXAMPLE_SCHEMA.example_function</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The function name.</p>
         * 
         * <strong>example:</strong>
         * <p>example_function</p>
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
         * <p>The list of full names of resources referenced by the function, returned as strings.</p>
         * 
         * <strong>example:</strong>
         * <p>[example_project.example_schema.example.jar]</p>
         */
        @NameInMap("resources")
        public String resources;

        /**
         * <p>The name of the target schema.</p>
         * 
         * <strong>example:</strong>
         * <p>example_schema</p>
         */
        @NameInMap("schema")
        public String schema;

        public static GetFunctionInfoResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetFunctionInfoResponseBodyData self = new GetFunctionInfoResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetFunctionInfoResponseBodyData set_class(String _class) {
            this._class = _class;
            return this;
        }
        public String get_class() {
            return this._class;
        }

        public GetFunctionInfoResponseBodyData setCreationTime(Long creationTime) {
            this.creationTime = creationTime;
            return this;
        }
        public Long getCreationTime() {
            return this.creationTime;
        }

        public GetFunctionInfoResponseBodyData setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetFunctionInfoResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetFunctionInfoResponseBodyData setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetFunctionInfoResponseBodyData setResources(String resources) {
            this.resources = resources;
            return this;
        }
        public String getResources() {
            return this.resources;
        }

        public GetFunctionInfoResponseBodyData setSchema(String schema) {
            this.schema = schema;
            return this;
        }
        public String getSchema() {
            return this.schema;
        }

    }

}
