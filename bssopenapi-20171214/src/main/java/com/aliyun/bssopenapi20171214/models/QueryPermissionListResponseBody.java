// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20171214.models;

import com.aliyun.tea.*;

public class QueryPermissionListResponseBody extends TeaModel {
    /**
     * <p>The status code.</p>
     * 
     * <strong>example:</strong>
     * <p>Success</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The response body.</p>
     */
    @NameInMap("Data")
    public QueryPermissionListResponseBodyData data;

    /**
     * <p>The message.</p>
     * 
     * <strong>example:</strong>
     * <p>Successful!</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>F6E29451-A3CD-4705-806D-0112D08F5C49</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static QueryPermissionListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryPermissionListResponseBody self = new QueryPermissionListResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryPermissionListResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public QueryPermissionListResponseBody setData(QueryPermissionListResponseBodyData data) {
        this.data = data;
        return this;
    }
    public QueryPermissionListResponseBodyData getData() {
        return this.data;
    }

    public QueryPermissionListResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public QueryPermissionListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public QueryPermissionListResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class QueryPermissionListResponseBodyDataPermissionList extends TeaModel {
        /**
         * <p>The expiration time of the permission. An empty value indicates that the permission is currently active. The time follows the ISO 8601 standard format in UTC, such as 2016-05-23T12:00:00Z (which is 20:00:00 on May 23, 2016 in UTC+8).</p>
         * 
         * <strong>example:</strong>
         * <p>2021-03-05T15:12Z</p>
         */
        @NameInMap("EndTime")
        public String endTime;

        /**
         * <p>The permission code.</p>
         * 
         * <strong>example:</strong>
         * <p>allow_synchronize_finance_identity</p>
         */
        @NameInMap("PermissionCode")
        public String permissionCode;

        /**
         * <p>The permission name.</p>
         * 
         * <strong>example:</strong>
         * <p>The master account allows the member account to share the credit identity of the master account</p>
         */
        @NameInMap("PermissionName")
        public String permissionName;

        /**
         * <p>The effective period of the permission. The time follows the ISO 8601 standard format in UTC, such as 2016-05-23T12:00:00Z (which is 20:00:00 on May 23, 2016 in UTC+8).</p>
         * 
         * <strong>example:</strong>
         * <p>2021-03-02T15:12Z</p>
         */
        @NameInMap("StartTime")
        public String startTime;

        public static QueryPermissionListResponseBodyDataPermissionList build(java.util.Map<String, ?> map) throws Exception {
            QueryPermissionListResponseBodyDataPermissionList self = new QueryPermissionListResponseBodyDataPermissionList();
            return TeaModel.build(map, self);
        }

        public QueryPermissionListResponseBodyDataPermissionList setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public QueryPermissionListResponseBodyDataPermissionList setPermissionCode(String permissionCode) {
            this.permissionCode = permissionCode;
            return this;
        }
        public String getPermissionCode() {
            return this.permissionCode;
        }

        public QueryPermissionListResponseBodyDataPermissionList setPermissionName(String permissionName) {
            this.permissionName = permissionName;
            return this;
        }
        public String getPermissionName() {
            return this.permissionName;
        }

        public QueryPermissionListResponseBodyDataPermissionList setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

    }

    public static class QueryPermissionListResponseBodyData extends TeaModel {
        /**
         * <p>The effective period of the relationship. An empty value indicates that the relationship has not expired and therefore has no expiration time.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-03-06T15:12Z</p>
         */
        @NameInMap("EndTime")
        public String endTime;

        /**
         * <p>The ID of the master account.</p>
         * 
         * <strong>example:</strong>
         * <p>1990699401005016</p>
         */
        @NameInMap("MasterId")
        public Long masterId;

        /**
         * <p>The ID of the member accounts.</p>
         * 
         * <strong>example:</strong>
         * <p>1851253838840762</p>
         */
        @NameInMap("MemberId")
        public Long memberId;

        /**
         * <p>The permission list.</p>
         */
        @NameInMap("PermissionList")
        public java.util.List<QueryPermissionListResponseBodyDataPermissionList> permissionList;

        /**
         * <p>The relationship policy. Valid values: FinancialManagement (financial management) and FinancialTrusteeship (finance trusteeship).</p>
         * 
         * <strong>example:</strong>
         * <p>FinancialManagement</p>
         */
        @NameInMap("RelationType")
        public String relationType;

        /**
         * <p>The time when the relationship was established. The time follows the ISO 8601 standard format in UTC, such as 2016-05-23T12:00:00Z (which is 20:00:00 on May 23, 2016 in UTC+8).</p>
         * 
         * <strong>example:</strong>
         * <p>2021-03-02T15:12Z</p>
         */
        @NameInMap("SetupTime")
        public String setupTime;

        /**
         * <p>The effective period of the relationship. The time follows the ISO 8601 standard format in UTC, such as 2016-05-23T12:00:00Z (which is 20:00:00 on May 23, 2016 in UTC+8).</p>
         * 
         * <strong>example:</strong>
         * <p>2021-03-02T15:12Z</p>
         */
        @NameInMap("StartTime")
        public String startTime;

        /**
         * <p>The relationship status. The value is an enumeration value of RelationshipStatusEnum.</p>
         * 
         * <strong>example:</strong>
         * <p>RELATED</p>
         */
        @NameInMap("State")
        public String state;

        public static QueryPermissionListResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            QueryPermissionListResponseBodyData self = new QueryPermissionListResponseBodyData();
            return TeaModel.build(map, self);
        }

        public QueryPermissionListResponseBodyData setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public QueryPermissionListResponseBodyData setMasterId(Long masterId) {
            this.masterId = masterId;
            return this;
        }
        public Long getMasterId() {
            return this.masterId;
        }

        public QueryPermissionListResponseBodyData setMemberId(Long memberId) {
            this.memberId = memberId;
            return this;
        }
        public Long getMemberId() {
            return this.memberId;
        }

        public QueryPermissionListResponseBodyData setPermissionList(java.util.List<QueryPermissionListResponseBodyDataPermissionList> permissionList) {
            this.permissionList = permissionList;
            return this;
        }
        public java.util.List<QueryPermissionListResponseBodyDataPermissionList> getPermissionList() {
            return this.permissionList;
        }

        public QueryPermissionListResponseBodyData setRelationType(String relationType) {
            this.relationType = relationType;
            return this;
        }
        public String getRelationType() {
            return this.relationType;
        }

        public QueryPermissionListResponseBodyData setSetupTime(String setupTime) {
            this.setupTime = setupTime;
            return this;
        }
        public String getSetupTime() {
            return this.setupTime;
        }

        public QueryPermissionListResponseBodyData setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

        public QueryPermissionListResponseBodyData setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

    }

}
