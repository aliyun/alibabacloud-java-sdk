// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListSchemasResponseBody extends TeaModel {
    /**
     * <p>The list of schemas on the current page and the pagination information.</p>
     */
    @NameInMap("data")
    public ListSchemasResponseBodyData data;

    /**
     * <p>The ID of the request. You can use the request ID to query request logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListSchemasResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListSchemasResponseBody self = new ListSchemasResponseBody();
        return TeaModel.build(map, self);
    }

    public ListSchemasResponseBody setData(ListSchemasResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListSchemasResponseBodyData getData() {
        return this.data;
    }

    public ListSchemasResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListSchemasResponseBodyDataSchemas extends TeaModel {
        /**
         * <p>The comment of the schema.</p>
         * 
         * <strong>example:</strong>
         * <p>Schema containing sample data</p>
         */
        @NameInMap("comment")
        public String comment;

        /**
         * <p>The creation time of the schema. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1793520000000</p>
         */
        @NameInMap("creationTime")
        public Long creationTime;

        /**
         * <p>The last modification time of the schema. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1793520000000</p>
         */
        @NameInMap("modifiedTime")
        public Long modifiedTime;

        /**
         * <p>The name of the schema.</p>
         * 
         * <strong>example:</strong>
         * <p>example_schema</p>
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
         * <p>The name of the target MaxCompute project.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        @NameInMap("projectName")
        public String projectName;

        /**
         * <p>The type of the schema.</p>
         * 
         * <strong>example:</strong>
         * <p>MANAGED</p>
         */
        @NameInMap("type")
        public String type;

        public static ListSchemasResponseBodyDataSchemas build(java.util.Map<String, ?> map) throws Exception {
            ListSchemasResponseBodyDataSchemas self = new ListSchemasResponseBodyDataSchemas();
            return TeaModel.build(map, self);
        }

        public ListSchemasResponseBodyDataSchemas setComment(String comment) {
            this.comment = comment;
            return this;
        }
        public String getComment() {
            return this.comment;
        }

        public ListSchemasResponseBodyDataSchemas setCreationTime(Long creationTime) {
            this.creationTime = creationTime;
            return this;
        }
        public Long getCreationTime() {
            return this.creationTime;
        }

        public ListSchemasResponseBodyDataSchemas setModifiedTime(Long modifiedTime) {
            this.modifiedTime = modifiedTime;
            return this;
        }
        public Long getModifiedTime() {
            return this.modifiedTime;
        }

        public ListSchemasResponseBodyDataSchemas setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListSchemasResponseBodyDataSchemas setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListSchemasResponseBodyDataSchemas setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public ListSchemasResponseBodyDataSchemas setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListSchemasResponseBodyData extends TeaModel {
        /**
         * <p>The pagination cursor for the next page. An empty value indicates that there are no more pages for the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>example_next_marker</p>
         */
        @NameInMap("marker")
        public String marker;

        /**
         * <p>The number of entries returned on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("maxItem")
        public Integer maxItem;

        /**
         * <p>The list of schemas on the current page.</p>
         */
        @NameInMap("schemas")
        public java.util.List<ListSchemasResponseBodyDataSchemas> schemas;

        public static ListSchemasResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListSchemasResponseBodyData self = new ListSchemasResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListSchemasResponseBodyData setMarker(String marker) {
            this.marker = marker;
            return this;
        }
        public String getMarker() {
            return this.marker;
        }

        public ListSchemasResponseBodyData setMaxItem(Integer maxItem) {
            this.maxItem = maxItem;
            return this;
        }
        public Integer getMaxItem() {
            return this.maxItem;
        }

        public ListSchemasResponseBodyData setSchemas(java.util.List<ListSchemasResponseBodyDataSchemas> schemas) {
            this.schemas = schemas;
            return this;
        }
        public java.util.List<ListSchemasResponseBodyDataSchemas> getSchemas() {
            return this.schemas;
        }

    }

}
