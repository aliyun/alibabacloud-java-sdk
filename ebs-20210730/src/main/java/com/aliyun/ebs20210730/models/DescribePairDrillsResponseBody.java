// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ebs20210730.models;

import com.aliyun.tea.*;

public class DescribePairDrillsResponseBody extends TeaModel {
    /**
     * <p>The collection of information about disaster recovery drills for the replication pair.</p>
     */
    @NameInMap("Drills")
    public java.util.List<DescribePairDrillsResponseBodyDrills> drills;

    /**
     * <p>The query token returned by the current call.</p>
     * 
     * <strong>example:</strong>
     * <p>AAAAAdDWBF2****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The page number for paged queries.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of records per page for paged queries.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>C46FF5A8-C5F0-4024-8262-B16B6392****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries returned for a paged query.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static DescribePairDrillsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribePairDrillsResponseBody self = new DescribePairDrillsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribePairDrillsResponseBody setDrills(java.util.List<DescribePairDrillsResponseBodyDrills> drills) {
        this.drills = drills;
        return this;
    }
    public java.util.List<DescribePairDrillsResponseBodyDrills> getDrills() {
        return this.drills;
    }

    public DescribePairDrillsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribePairDrillsResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribePairDrillsResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribePairDrillsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribePairDrillsResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class DescribePairDrillsResponseBodyDrills extends TeaModel {
        /**
         * <p>The drill disk ID.</p>
         * 
         * <strong>example:</strong>
         * <p>d-xxx</p>
         */
        @NameInMap("DrillDiskId")
        public String drillDiskId;

        /**
         * <p>The drill disk status. Valid values:</p>
         * <ul>
         * <li>created: The disk was created.</li>
         * <li>deleted: The disk was deleted.</li>
         * <li>creating: The disk is being created.</li>
         * <li>deleting: The disk is being deleted.</li>
         * </ul>
         * <blockquote>
         * <p>In addition to the drill disk status, the error code details for disk creation or deletion failures can also be displayed.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>created</p>
         */
        @NameInMap("DrillDiskStatus")
        public String drillDiskStatus;

        /**
         * <p>The drill ID.</p>
         * 
         * <strong>example:</strong>
         * <p>drill-xxx</p>
         */
        @NameInMap("DrillId")
        public String drillId;

        /**
         * <p>The recovery point for the drill. The value of this parameter is a timestamp. Unit: seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1690855931</p>
         */
        @NameInMap("RecoverPoint")
        public Long recoverPoint;

        /**
         * <p>The start time of the drill. The value of this parameter is a timestamp. Unit: seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1690855888</p>
         */
        @NameInMap("StartAt")
        public Long startAt;

        /**
         * <p>The drill status. Valid values:</p>
         * <ul>
         * <li>execute_failed: The execution failed.</li>
         * <li>executed: The drill was executed.</li>
         * <li>executing: The drill is being executed.</li>
         * <li>clear_failed: The cleanup failed.</li>
         * <li>clearing: The cleanup is in progress.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>executing</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The error message for a task execution failure.</p>
         * 
         * <strong>example:</strong>
         * <p>PAIR_SYNCPOINT_NOT_FOUND</p>
         */
        @NameInMap("StatusMessage")
        public String statusMessage;

        public static DescribePairDrillsResponseBodyDrills build(java.util.Map<String, ?> map) throws Exception {
            DescribePairDrillsResponseBodyDrills self = new DescribePairDrillsResponseBodyDrills();
            return TeaModel.build(map, self);
        }

        public DescribePairDrillsResponseBodyDrills setDrillDiskId(String drillDiskId) {
            this.drillDiskId = drillDiskId;
            return this;
        }
        public String getDrillDiskId() {
            return this.drillDiskId;
        }

        public DescribePairDrillsResponseBodyDrills setDrillDiskStatus(String drillDiskStatus) {
            this.drillDiskStatus = drillDiskStatus;
            return this;
        }
        public String getDrillDiskStatus() {
            return this.drillDiskStatus;
        }

        public DescribePairDrillsResponseBodyDrills setDrillId(String drillId) {
            this.drillId = drillId;
            return this;
        }
        public String getDrillId() {
            return this.drillId;
        }

        public DescribePairDrillsResponseBodyDrills setRecoverPoint(Long recoverPoint) {
            this.recoverPoint = recoverPoint;
            return this;
        }
        public Long getRecoverPoint() {
            return this.recoverPoint;
        }

        public DescribePairDrillsResponseBodyDrills setStartAt(Long startAt) {
            this.startAt = startAt;
            return this;
        }
        public Long getStartAt() {
            return this.startAt;
        }

        public DescribePairDrillsResponseBodyDrills setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribePairDrillsResponseBodyDrills setStatusMessage(String statusMessage) {
            this.statusMessage = statusMessage;
            return this;
        }
        public String getStatusMessage() {
            return this.statusMessage;
        }

    }

}
