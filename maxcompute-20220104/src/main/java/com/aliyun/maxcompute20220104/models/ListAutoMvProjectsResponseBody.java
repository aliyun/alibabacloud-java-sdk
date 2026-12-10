// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoMvProjectsResponseBody extends TeaModel {
    /**
     * <p>The list of project configurations and the cursor pagination information.</p>
     */
    @NameInMap("data")
    public ListAutoMvProjectsResponseBodyData data;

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
     * <p>The unique identifier of the API request. Provide this identifier when you troubleshoot call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListAutoMvProjectsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAutoMvProjectsResponseBody self = new ListAutoMvProjectsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAutoMvProjectsResponseBody setData(ListAutoMvProjectsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListAutoMvProjectsResponseBodyData getData() {
        return this.data;
    }

    public ListAutoMvProjectsResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListAutoMvProjectsResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListAutoMvProjectsResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListAutoMvProjectsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAutoMvProjectsResponseBodyDataDataList extends TeaModel {
        /**
         * <p>Indicates whether automatic materialized views are enabled.</p>
         */
        @NameInMap("enable")
        public Boolean enable;

        /**
         * <p>The name of the MaxCompute project.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The storage quota for automatic materialized views, in GB. A value of -1 indicates that no quota is configured.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("storageSize")
        public Long storageSize;

        /**
         * <p><strong>[Deprecated]</strong> Do not rely on this field. This operation does not populate this field.</p>
         */
        @NameInMap("systemGrayscale")
        @Deprecated
        public Boolean systemGrayscale;

        public static ListAutoMvProjectsResponseBodyDataDataList build(java.util.Map<String, ?> map) throws Exception {
            ListAutoMvProjectsResponseBodyDataDataList self = new ListAutoMvProjectsResponseBodyDataDataList();
            return TeaModel.build(map, self);
        }

        public ListAutoMvProjectsResponseBodyDataDataList setEnable(Boolean enable) {
            this.enable = enable;
            return this;
        }
        public Boolean getEnable() {
            return this.enable;
        }

        public ListAutoMvProjectsResponseBodyDataDataList setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public ListAutoMvProjectsResponseBodyDataDataList setStorageSize(Long storageSize) {
            this.storageSize = storageSize;
            return this;
        }
        public Long getStorageSize() {
            return this.storageSize;
        }

        @Deprecated
        public ListAutoMvProjectsResponseBodyDataDataList setSystemGrayscale(Boolean systemGrayscale) {
            this.systemGrayscale = systemGrayscale;
            return this;
        }
        public Boolean getSystemGrayscale() {
            return this.systemGrayscale;
        }

    }

    public static class ListAutoMvProjectsResponseBodyData extends TeaModel {
        /**
         * <p>The list of automatic materialized view configurations for the projects.</p>
         */
        @NameInMap("dataList")
        public java.util.List<ListAutoMvProjectsResponseBodyDataDataList> dataList;

        /**
         * <p>The pagination cursor for the next page.</p>
         * 
         * <strong>example:</strong>
         * <p>example_next_marker</p>
         */
        @NameInMap("marker")
        public String marker;

        /**
         * <p>The maximum number of records returned on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("maxItem")
        public Integer maxItem;

        public static ListAutoMvProjectsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListAutoMvProjectsResponseBodyData self = new ListAutoMvProjectsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListAutoMvProjectsResponseBodyData setDataList(java.util.List<ListAutoMvProjectsResponseBodyDataDataList> dataList) {
            this.dataList = dataList;
            return this;
        }
        public java.util.List<ListAutoMvProjectsResponseBodyDataDataList> getDataList() {
            return this.dataList;
        }

        public ListAutoMvProjectsResponseBodyData setMarker(String marker) {
            this.marker = marker;
            return this;
        }
        public String getMarker() {
            return this.marker;
        }

        public ListAutoMvProjectsResponseBodyData setMaxItem(Integer maxItem) {
            this.maxItem = maxItem;
            return this;
        }
        public Integer getMaxItem() {
            return this.maxItem;
        }

    }

}
