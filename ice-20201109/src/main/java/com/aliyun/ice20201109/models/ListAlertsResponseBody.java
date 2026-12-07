// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ice20201109.models;

import com.aliyun.tea.*;

public class ListAlertsResponseBody extends TeaModel {
    /**
     * <p>The list of alerts.</p>
     */
    @NameInMap("Alerts")
    public java.util.List<ListAlertsResponseBodyAlerts> alerts;

    /**
     * <p>The current page number. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNo")
    public Integer pageNo;

    /**
     * <p>The page size, which is the number of entries per page. Default value: 10. Maximum value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p><strong>The request ID.</strong></p>
     * 
     * <strong>example:</strong>
     * <p>xxx-xxxx-xxxxx-xxxx</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries that meet the conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListAlertsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAlertsResponseBody self = new ListAlertsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAlertsResponseBody setAlerts(java.util.List<ListAlertsResponseBodyAlerts> alerts) {
        this.alerts = alerts;
        return this;
    }
    public java.util.List<ListAlertsResponseBodyAlerts> getAlerts() {
        return this.alerts;
    }

    public ListAlertsResponseBody setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }
    public Integer getPageNo() {
        return this.pageNo;
    }

    public ListAlertsResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListAlertsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAlertsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListAlertsResponseBodyAlerts extends TeaModel {
        /**
         * <p>The alert category identifier, returned as a number by the server. Valid values:</p>
         * <ul>
         * <li>0: Scheduling error (SchedulingError).</li>
         * <li>1: Playback alert (PlayBackWarning).</li>
         * <li>2: Information (Info).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Category")
        public String category;

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>SourceCodecNotMatch</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-07-16T10:03Z</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The modification time.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-07-16T10:03Z</p>
         */
        @NameInMap("GmtModified")
        public String gmtModified;

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>At least two source&quot;s codec does not match which may affect the playback effect. Info: SourceGroup: group1, Source:MySource,Codec:[mp4a.40.2, avc1.64001f] and Source:MySource2,Codec:[mp4a.40.2, hev1.1.6.L120.90]</p>
         */
        @NameInMap("Message")
        public String message;

        /**
         * <p>The ARNs of related resources.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ims:mediaWeaver:<regionId>:<userId>:vodSource/mySourceLocation/MySource</p>
         */
        @NameInMap("RelatedResourceArns")
        public String relatedResourceArns;

        /**
         * <p>The ARN of the resource.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ims:mediaWeaver:<regionId>:<userId>:program/<channelName>/<programName></p>
         */
        @NameInMap("ResourceArn")
        public String resourceArn;

        public static ListAlertsResponseBodyAlerts build(java.util.Map<String, ?> map) throws Exception {
            ListAlertsResponseBodyAlerts self = new ListAlertsResponseBodyAlerts();
            return TeaModel.build(map, self);
        }

        public ListAlertsResponseBodyAlerts setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public ListAlertsResponseBodyAlerts setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public ListAlertsResponseBodyAlerts setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public ListAlertsResponseBodyAlerts setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public ListAlertsResponseBodyAlerts setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public ListAlertsResponseBodyAlerts setRelatedResourceArns(String relatedResourceArns) {
            this.relatedResourceArns = relatedResourceArns;
            return this;
        }
        public String getRelatedResourceArns() {
            return this.relatedResourceArns;
        }

        public ListAlertsResponseBodyAlerts setResourceArn(String resourceArn) {
            this.resourceArn = resourceArn;
            return this;
        }
        public String getResourceArn() {
            return this.resourceArn;
        }

    }

}
