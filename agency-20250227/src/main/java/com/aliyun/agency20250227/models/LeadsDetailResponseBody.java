// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class LeadsDetailResponseBody extends TeaModel {
    /**
     * <p>The detailed information about the access denial when RAM permissions are missing.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The returned data.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("Data")
    public LeadsDetailResponseBodyData data;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The message.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The message. This parameter is the same as Message.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("Msg")
    public String msg;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>01A0FA67-A598-54F4-95F5-F57AE19E6D5C</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static LeadsDetailResponseBody build(java.util.Map<String, ?> map) throws Exception {
        LeadsDetailResponseBody self = new LeadsDetailResponseBody();
        return TeaModel.build(map, self);
    }

    public LeadsDetailResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public LeadsDetailResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public LeadsDetailResponseBody setData(LeadsDetailResponseBodyData data) {
        this.data = data;
        return this;
    }
    public LeadsDetailResponseBodyData getData() {
        return this.data;
    }

    public LeadsDetailResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public LeadsDetailResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public LeadsDetailResponseBody setMsg(String msg) {
        this.msg = msg;
        return this;
    }
    public String getMsg() {
        return this.msg;
    }

    public LeadsDetailResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class LeadsDetailResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the assigned employee.</p>
         * 
         * <strong>example:</strong>
         * <p>12231</p>
         */
        @NameInMap("AssignedEmpId")
        public String assignedEmpId;

        /**
         * <p>The name of the assigned employee.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        @NameInMap("AssignedEmpName")
        public String assignedEmpName;

        /**
         * <p>The customer CID.</p>
         */
        @NameInMap("Cid")
        public Long cid;

        /**
         * <p>The customer name.</p>
         * 
         * <strong>example:</strong>
         * <p>XXXX Co., Ltd</p>
         */
        @NameInMap("CustomerName")
        public String customerName;

        /**
         * <p>The creation time. The value is a millisecond timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1556529050000</p>
         */
        @NameInMap("GmtCreate")
        public Long gmtCreate;

        /**
         * <p>The time of the last operation. The value is a millisecond timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1556529050000</p>
         */
        @NameInMap("GmtLastOperate")
        public Long gmtLastOperate;

        /**
         * <p>The end time of the protection period. The value is a millisecond timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1556529050000</p>
         */
        @NameInMap("GmtProtectionEnd")
        public Long gmtProtectionEnd;

        /**
         * <p>The lead ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1231</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The lead name.</p>
         * 
         * <strong>example:</strong>
         * <p>MaaS-Customers who called Qwen series models on Model Studio in the last 30 days-Enterprise</p>
         */
        @NameInMap("LeadsName")
        public String leadsName;

        /**
         * <p>The lead status. Valid values: 1: Pending. 2: Following up. 3: No interest. 4: Interested. 5: Expired.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("LeadsStatus")
        public Integer leadsStatus;

        /**
         * <p>The lead tag.</p>
         * 
         * <strong>example:</strong>
         * <p>maas</p>
         */
        @NameInMap("LeadsTag")
        public String leadsTag;

        /**
         * <p>The lead type.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("LeadsType")
        public Integer leadsType;

        /**
         * <p>The name of the last operator.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        @NameInMap("OperatorName")
        public String operatorName;

        /**
         * <p>The recommendation reason.</p>
         * 
         * <strong>example:</strong>
         * <p>The customer is an unassociated enterprise in the public pool and has called Qwen series models on the Model Studio platform in the last 30 days. Follow up on the customer&quot;s MaaS-related requirements</p>
         */
        @NameInMap("RecommendReason")
        public String recommendReason;

        public static LeadsDetailResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            LeadsDetailResponseBodyData self = new LeadsDetailResponseBodyData();
            return TeaModel.build(map, self);
        }

        public LeadsDetailResponseBodyData setAssignedEmpId(String assignedEmpId) {
            this.assignedEmpId = assignedEmpId;
            return this;
        }
        public String getAssignedEmpId() {
            return this.assignedEmpId;
        }

        public LeadsDetailResponseBodyData setAssignedEmpName(String assignedEmpName) {
            this.assignedEmpName = assignedEmpName;
            return this;
        }
        public String getAssignedEmpName() {
            return this.assignedEmpName;
        }

        public LeadsDetailResponseBodyData setCid(Long cid) {
            this.cid = cid;
            return this;
        }
        public Long getCid() {
            return this.cid;
        }

        public LeadsDetailResponseBodyData setCustomerName(String customerName) {
            this.customerName = customerName;
            return this;
        }
        public String getCustomerName() {
            return this.customerName;
        }

        public LeadsDetailResponseBodyData setGmtCreate(Long gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        public LeadsDetailResponseBodyData setGmtLastOperate(Long gmtLastOperate) {
            this.gmtLastOperate = gmtLastOperate;
            return this;
        }
        public Long getGmtLastOperate() {
            return this.gmtLastOperate;
        }

        public LeadsDetailResponseBodyData setGmtProtectionEnd(Long gmtProtectionEnd) {
            this.gmtProtectionEnd = gmtProtectionEnd;
            return this;
        }
        public Long getGmtProtectionEnd() {
            return this.gmtProtectionEnd;
        }

        public LeadsDetailResponseBodyData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public LeadsDetailResponseBodyData setLeadsName(String leadsName) {
            this.leadsName = leadsName;
            return this;
        }
        public String getLeadsName() {
            return this.leadsName;
        }

        public LeadsDetailResponseBodyData setLeadsStatus(Integer leadsStatus) {
            this.leadsStatus = leadsStatus;
            return this;
        }
        public Integer getLeadsStatus() {
            return this.leadsStatus;
        }

        public LeadsDetailResponseBodyData setLeadsTag(String leadsTag) {
            this.leadsTag = leadsTag;
            return this;
        }
        public String getLeadsTag() {
            return this.leadsTag;
        }

        public LeadsDetailResponseBodyData setLeadsType(Integer leadsType) {
            this.leadsType = leadsType;
            return this;
        }
        public Integer getLeadsType() {
            return this.leadsType;
        }

        public LeadsDetailResponseBodyData setOperatorName(String operatorName) {
            this.operatorName = operatorName;
            return this;
        }
        public String getOperatorName() {
            return this.operatorName;
        }

        public LeadsDetailResponseBodyData setRecommendReason(String recommendReason) {
            this.recommendReason = recommendReason;
            return this;
        }
        public String getRecommendReason() {
            return this.recommendReason;
        }

    }

}
