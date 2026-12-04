// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListImagesResponseBody extends TeaModel {
    /**
     * <p>The list of images and cursor pagination information.</p>
     */
    @NameInMap("data")
    public ListImagesResponseBodyData data;

    /**
     * <p>The error code returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidArgument</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>The specified parameter is invalid.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique identifier for the API request. Provide this identifier when troubleshooting issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListImagesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListImagesResponseBody self = new ListImagesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListImagesResponseBody setData(ListImagesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListImagesResponseBodyData getData() {
        return this.data;
    }

    public ListImagesResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListImagesResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListImagesResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListImagesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListImagesResponseBodyDataDataList extends TeaModel {
        /**
         * <p>The image description.</p>
         * 
         * <strong>example:</strong>
         * <p>Python data processing environment</p>
         */
        @NameInMap("comment")
        public String comment;

        /**
         * <p>The creation time of the custom image. The value is a UNIX timestamp in seconds. This field is omitted for built-in images.</p>
         * 
         * <strong>example:</strong>
         * <p>1795132800</p>
         */
        @NameInMap("createTime")
        public Long createTime;

        /**
         * <p>The label of the built-in image. This field is omitted for custom images.</p>
         * 
         * <strong>example:</strong>
         * <p>Python</p>
         */
        @NameInMap("label")
        public String label;

        /**
         * <p>The name of the image.</p>
         * 
         * <strong>example:</strong>
         * <p>example_python_image</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The source address of the custom image in Container Registry. The address includes the namespace, repository, and version tag.</p>
         * 
         * <strong>example:</strong>
         * <p>registry.cn-hangzhou.aliyuncs.com/example_namespace/example_python:1.0</p>
         */
        @NameInMap("repository")
        public String repository;

        /**
         * <p>The size of the custom image. The value is a string that contains the numeric value and unit. This field is omitted for built-in images.</p>
         * 
         * <strong>example:</strong>
         * <p>256MB</p>
         */
        @NameInMap("size")
        public String size;

        /**
         * <p>The status of the custom image. Valid values: INITIALIZING (initializing), SUCCESS (normal), FAILED (failed), and DELETING (deleting). This field is omitted for built-in images.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The version of the built-in image. For custom images, you can view the tag from the image source address.</p>
         * 
         * <strong>example:</strong>
         * <p>3.11</p>
         */
        @NameInMap("version")
        public String version;

        public static ListImagesResponseBodyDataDataList build(java.util.Map<String, ?> map) throws Exception {
            ListImagesResponseBodyDataDataList self = new ListImagesResponseBodyDataDataList();
            return TeaModel.build(map, self);
        }

        public ListImagesResponseBodyDataDataList setComment(String comment) {
            this.comment = comment;
            return this;
        }
        public String getComment() {
            return this.comment;
        }

        public ListImagesResponseBodyDataDataList setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public ListImagesResponseBodyDataDataList setLabel(String label) {
            this.label = label;
            return this;
        }
        public String getLabel() {
            return this.label;
        }

        public ListImagesResponseBodyDataDataList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListImagesResponseBodyDataDataList setRepository(String repository) {
            this.repository = repository;
            return this;
        }
        public String getRepository() {
            return this.repository;
        }

        public ListImagesResponseBodyDataDataList setSize(String size) {
            this.size = size;
            return this;
        }
        public String getSize() {
            return this.size;
        }

        public ListImagesResponseBodyDataDataList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListImagesResponseBodyDataDataList setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class ListImagesResponseBodyData extends TeaModel {
        /**
         * <p>The list of images that meet the query conditions.</p>
         */
        @NameInMap("dataList")
        public java.util.List<ListImagesResponseBodyDataDataList> dataList;

        /**
         * <p>The pagination cursor for the next page.</p>
         * 
         * <strong>example:</strong>
         * <p>example_next_marker</p>
         */
        @NameInMap("marker")
        public String marker;

        /**
         * <p>The maximum number of entries to return in this query.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("maxItem")
        public Integer maxItem;

        public static ListImagesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListImagesResponseBodyData self = new ListImagesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListImagesResponseBodyData setDataList(java.util.List<ListImagesResponseBodyDataDataList> dataList) {
            this.dataList = dataList;
            return this;
        }
        public java.util.List<ListImagesResponseBodyDataDataList> getDataList() {
            return this.dataList;
        }

        public ListImagesResponseBodyData setMarker(String marker) {
            this.marker = marker;
            return this;
        }
        public String getMarker() {
            return this.marker;
        }

        public ListImagesResponseBodyData setMaxItem(Integer maxItem) {
            this.maxItem = maxItem;
            return this;
        }
        public Integer getMaxItem() {
            return this.maxItem;
        }

    }

}
