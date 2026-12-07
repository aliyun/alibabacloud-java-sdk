// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListProjectDrProgressResponseBody extends TeaModel {
    /**
     * <p>The paging query results for the zone-disaster recovery transform progress of projects.</p>
     */
    @NameInMap("data")
    public ListProjectDrProgressResponseBodyData data;

    /**
     * <p>The error code. This field is empty if the query succeeds.</p>
     * 
     * <strong>example:</strong>
     * <p>NO_PERMISSION</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message. This field is empty if the query succeeds.</p>
     * 
     * <strong>example:</strong>
     * <p>Access denied.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code in the response body. This field is empty if the query succeeds.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique identifier of the request. You can use this ID for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>4C10A9B2-301D-4D8F-A772-7EC99C000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListProjectDrProgressResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListProjectDrProgressResponseBody self = new ListProjectDrProgressResponseBody();
        return TeaModel.build(map, self);
    }

    public ListProjectDrProgressResponseBody setData(ListProjectDrProgressResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListProjectDrProgressResponseBodyData getData() {
        return this.data;
    }

    public ListProjectDrProgressResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListProjectDrProgressResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListProjectDrProgressResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListProjectDrProgressResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListProjectDrProgressResponseBodyDataDisasterRecoveriesProgress extends TeaModel {
        /**
         * <p>The storage disaster recovery status of the project. A value of preparing indicates that the feature is being enabled. A value of inuse indicates that the feature is enabled. A value of shrinking indicates that the feature is being disabled. A value of normal indicates that the storage is restored to normal. A value of failed indicates that the switchover failed. If progress data is missing for a project in the list, the system returns preparing for the project and sets the progress to 0.0.</p>
         * 
         * <strong>example:</strong>
         * <p>preparing</p>
         */
        @NameInMap("drStatus")
        public String drStatus;

        /**
         * <p>The completion percentage of the current enable or disable operation. Valid values: 0.0 to 1.0. For example, a value of 0.75 indicates that the current operation is 75% complete. The system returns 1.0 if the switchover succeeds, and 0.0 if the switchover fails. The system also returns 1.0 if no objects are included in the statistics during the switchover. You must determine the actual status by checking this value together with drStatus.</p>
         * 
         * <strong>example:</strong>
         * <p>0.75</p>
         */
        @NameInMap("progress")
        public Double progress;

        /**
         * <p>The name of the project that corresponds to the progress record.</p>
         * 
         * <strong>example:</strong>
         * <p>demo_sales_prod</p>
         */
        @NameInMap("projectName")
        public String projectName;

        public static ListProjectDrProgressResponseBodyDataDisasterRecoveriesProgress build(java.util.Map<String, ?> map) throws Exception {
            ListProjectDrProgressResponseBodyDataDisasterRecoveriesProgress self = new ListProjectDrProgressResponseBodyDataDisasterRecoveriesProgress();
            return TeaModel.build(map, self);
        }

        public ListProjectDrProgressResponseBodyDataDisasterRecoveriesProgress setDrStatus(String drStatus) {
            this.drStatus = drStatus;
            return this;
        }
        public String getDrStatus() {
            return this.drStatus;
        }

        public ListProjectDrProgressResponseBodyDataDisasterRecoveriesProgress setProgress(Double progress) {
            this.progress = progress;
            return this;
        }
        public Double getProgress() {
            return this.progress;
        }

        public ListProjectDrProgressResponseBodyDataDisasterRecoveriesProgress setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

    }

    public static class ListProjectDrProgressResponseBodyData extends TeaModel {
        /**
         * <p>The list of project progress entries on the current page. If an empty list is returned, the pagination fields are omitted from the response.</p>
         */
        @NameInMap("disasterRecoveriesProgress")
        public java.util.List<ListProjectDrProgressResponseBodyDataDisasterRecoveriesProgress> disasterRecoveriesProgress;

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("pageNumber")
        public Long pageNumber;

        /**
         * <p>The actual page size.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("pageSize")
        public Long pageSize;

        /**
         * <p>The total number of disaster recovery registration records that meet the filter conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("totalCount")
        public Long totalCount;

        public static ListProjectDrProgressResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListProjectDrProgressResponseBodyData self = new ListProjectDrProgressResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListProjectDrProgressResponseBodyData setDisasterRecoveriesProgress(java.util.List<ListProjectDrProgressResponseBodyDataDisasterRecoveriesProgress> disasterRecoveriesProgress) {
            this.disasterRecoveriesProgress = disasterRecoveriesProgress;
            return this;
        }
        public java.util.List<ListProjectDrProgressResponseBodyDataDisasterRecoveriesProgress> getDisasterRecoveriesProgress() {
            return this.disasterRecoveriesProgress;
        }

        public ListProjectDrProgressResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public ListProjectDrProgressResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public ListProjectDrProgressResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
