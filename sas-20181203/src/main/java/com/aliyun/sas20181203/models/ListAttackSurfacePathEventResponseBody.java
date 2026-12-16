// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListAttackSurfacePathEventResponseBody extends TeaModel {
    /**
     * <p>The list of attack surface path events. Each item corresponds to an attack path that ends at the specified asset.</p>
     */
    @NameInMap("AttackSurfacePathEventList")
    public java.util.List<ListAttackSurfacePathEventResponseBodyAttackSurfacePathEventList> attackSurfacePathEventList;

    /**
     * <p>The pagination information.</p>
     */
    @NameInMap("PageInfo")
    public ListAttackSurfacePathEventResponseBodyPageInfo pageInfo;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>3956048F-9D73-5EDB-834B-4827BB48****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListAttackSurfacePathEventResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAttackSurfacePathEventResponseBody self = new ListAttackSurfacePathEventResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAttackSurfacePathEventResponseBody setAttackSurfacePathEventList(java.util.List<ListAttackSurfacePathEventResponseBodyAttackSurfacePathEventList> attackSurfacePathEventList) {
        this.attackSurfacePathEventList = attackSurfacePathEventList;
        return this;
    }
    public java.util.List<ListAttackSurfacePathEventResponseBodyAttackSurfacePathEventList> getAttackSurfacePathEventList() {
        return this.attackSurfacePathEventList;
    }

    public ListAttackSurfacePathEventResponseBody setPageInfo(ListAttackSurfacePathEventResponseBodyPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }
    public ListAttackSurfacePathEventResponseBodyPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public ListAttackSurfacePathEventResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAttackSurfacePathEventResponseBodyAttackSurfacePathEventList extends TeaModel {
        /**
         * <p>The ID of the path event.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("EventId")
        public Long eventId;

        /**
         * <p>The time when the path was last discovered. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1742869699000</p>
         */
        @NameInMap("LastTime")
        public Long lastTime;

        /**
         * <p>The length of the path, which is the number of nodes included in the path.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("PathLength")
        public Integer pathLength;

        /**
         * <p>The path name description. The readable text is returned in the language specified by Lang.</p>
         * 
         * <strong>example:</strong>
         * <p>Internet Exposure attack path to expose</p>
         */
        @NameInMap("PathNameDesc")
        public String pathNameDesc;

        /**
         * <p>The list of path type tags, which indicates the combination of attack techniques used in the path.</p>
         */
        @NameInMap("PathType")
        public java.util.List<String> pathType;

        /**
         * <p>The list of path type descriptions, which corresponds to PathType one by one. The readable text is returned in the language specified by Lang.</p>
         */
        @NameInMap("PathTypeDesc")
        public java.util.List<String> pathTypeDesc;

        /**
         * <p>The risk level of the path. Valid values:</p>
         * <ul>
         * <li><strong>high</strong>: High risk. The score is not lower than the high-risk threshold, which is 80 by default.</li>
         * <li><strong>medium</strong>: Medium risk. The score is not lower than the medium-risk threshold, which is 50 by default.</li>
         * <li><strong>low</strong>: Low risk. The score is lower than the medium-risk threshold.
         * The thresholds are configurable on the server side.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>high</p>
         */
        @NameInMap("RiskLevel")
        public String riskLevel;

        /**
         * <p>The total number of risks on the path, which is the sum of the number of risks at each node on the path.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("RiskNodeCount")
        public Integer riskNodeCount;

        /**
         * <p>The security score of the path. A higher score indicates a higher risk. The score is calculated based on the weighted sum of the number of risk nodes, the number of sensitive assets, and the path length. The maximum score is 10, and the score is rounded to two decimal places. The weights are configurable on the server side. The risk level is determined by comparing this score with thresholds.</p>
         * 
         * <strong>example:</strong>
         * <p>6.72</p>
         */
        @NameInMap("SecurityScore")
        public Float securityScore;

        public static ListAttackSurfacePathEventResponseBodyAttackSurfacePathEventList build(java.util.Map<String, ?> map) throws Exception {
            ListAttackSurfacePathEventResponseBodyAttackSurfacePathEventList self = new ListAttackSurfacePathEventResponseBodyAttackSurfacePathEventList();
            return TeaModel.build(map, self);
        }

        public ListAttackSurfacePathEventResponseBodyAttackSurfacePathEventList setEventId(Long eventId) {
            this.eventId = eventId;
            return this;
        }
        public Long getEventId() {
            return this.eventId;
        }

        public ListAttackSurfacePathEventResponseBodyAttackSurfacePathEventList setLastTime(Long lastTime) {
            this.lastTime = lastTime;
            return this;
        }
        public Long getLastTime() {
            return this.lastTime;
        }

        public ListAttackSurfacePathEventResponseBodyAttackSurfacePathEventList setPathLength(Integer pathLength) {
            this.pathLength = pathLength;
            return this;
        }
        public Integer getPathLength() {
            return this.pathLength;
        }

        public ListAttackSurfacePathEventResponseBodyAttackSurfacePathEventList setPathNameDesc(String pathNameDesc) {
            this.pathNameDesc = pathNameDesc;
            return this;
        }
        public String getPathNameDesc() {
            return this.pathNameDesc;
        }

        public ListAttackSurfacePathEventResponseBodyAttackSurfacePathEventList setPathType(java.util.List<String> pathType) {
            this.pathType = pathType;
            return this;
        }
        public java.util.List<String> getPathType() {
            return this.pathType;
        }

        public ListAttackSurfacePathEventResponseBodyAttackSurfacePathEventList setPathTypeDesc(java.util.List<String> pathTypeDesc) {
            this.pathTypeDesc = pathTypeDesc;
            return this;
        }
        public java.util.List<String> getPathTypeDesc() {
            return this.pathTypeDesc;
        }

        public ListAttackSurfacePathEventResponseBodyAttackSurfacePathEventList setRiskLevel(String riskLevel) {
            this.riskLevel = riskLevel;
            return this;
        }
        public String getRiskLevel() {
            return this.riskLevel;
        }

        public ListAttackSurfacePathEventResponseBodyAttackSurfacePathEventList setRiskNodeCount(Integer riskNodeCount) {
            this.riskNodeCount = riskNodeCount;
            return this;
        }
        public Integer getRiskNodeCount() {
            return this.riskNodeCount;
        }

        public ListAttackSurfacePathEventResponseBodyAttackSurfacePathEventList setSecurityScore(Float securityScore) {
            this.securityScore = securityScore;
            return this;
        }
        public Float getSecurityScore() {
            return this.securityScore;
        }

    }

    public static class ListAttackSurfacePathEventResponseBodyPageInfo extends TeaModel {
        /**
         * <p>The number of entries displayed on the current page during paging in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Count")
        public Integer count;

        /**
         * <p>The page number of the current page displayed during paging in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CurrentPage")
        public Integer currentPage;

        /**
         * <p>The number of entries returned per page. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of attack paths that end at the specified asset and meet the filter conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListAttackSurfacePathEventResponseBodyPageInfo build(java.util.Map<String, ?> map) throws Exception {
            ListAttackSurfacePathEventResponseBodyPageInfo self = new ListAttackSurfacePathEventResponseBodyPageInfo();
            return TeaModel.build(map, self);
        }

        public ListAttackSurfacePathEventResponseBodyPageInfo setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

        public ListAttackSurfacePathEventResponseBodyPageInfo setCurrentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        public ListAttackSurfacePathEventResponseBodyPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListAttackSurfacePathEventResponseBodyPageInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
