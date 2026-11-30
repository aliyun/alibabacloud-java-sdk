// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.marketing_event20210101.models;

import com.aliyun.tea.*;

public class QueryAllActivityInfoResponseBody extends TeaModel {
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    @NameInMap("Code")
    public String code;

    @NameInMap("Data")
    public java.util.List<QueryAllActivityInfoResponseBodyData> data;

    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    @NameInMap("Message")
    public String message;

    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("Success")
    public Boolean success;

    public static QueryAllActivityInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryAllActivityInfoResponseBody self = new QueryAllActivityInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryAllActivityInfoResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public QueryAllActivityInfoResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public QueryAllActivityInfoResponseBody setData(java.util.List<QueryAllActivityInfoResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<QueryAllActivityInfoResponseBodyData> getData() {
        return this.data;
    }

    public QueryAllActivityInfoResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public QueryAllActivityInfoResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public QueryAllActivityInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public QueryAllActivityInfoResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class QueryAllActivityInfoResponseBodyData extends TeaModel {
        @NameInMap("ActivityId")
        public Long activityId;

        @NameInMap("ChannelName")
        public String channelName;

        @NameInMap("CompanyName")
        public String companyName;

        /**
         * <p>返回当前报名实际关联的有效标签。无标签时为空数组。</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;VIP&quot;, &quot;思辨场&quot;]</p>
         */
        @NameInMap("CustomerLabels")
        public java.util.List<String> customerLabels;

        @NameInMap("CustomerName")
        public String customerName;

        @NameInMap("Email")
        public String email;

        @NameInMap("Id")
        public Long id;

        @NameInMap("IsVipCustomer")
        public String isVipCustomer;

        @NameInMap("Mobile")
        public String mobile;

        @NameInMap("QRCode")
        public String QRCode;

        @NameInMap("ReportFields")
        public String reportFields;

        public static QueryAllActivityInfoResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            QueryAllActivityInfoResponseBodyData self = new QueryAllActivityInfoResponseBodyData();
            return TeaModel.build(map, self);
        }

        public QueryAllActivityInfoResponseBodyData setActivityId(Long activityId) {
            this.activityId = activityId;
            return this;
        }
        public Long getActivityId() {
            return this.activityId;
        }

        public QueryAllActivityInfoResponseBodyData setChannelName(String channelName) {
            this.channelName = channelName;
            return this;
        }
        public String getChannelName() {
            return this.channelName;
        }

        public QueryAllActivityInfoResponseBodyData setCompanyName(String companyName) {
            this.companyName = companyName;
            return this;
        }
        public String getCompanyName() {
            return this.companyName;
        }

        public QueryAllActivityInfoResponseBodyData setCustomerLabels(java.util.List<String> customerLabels) {
            this.customerLabels = customerLabels;
            return this;
        }
        public java.util.List<String> getCustomerLabels() {
            return this.customerLabels;
        }

        public QueryAllActivityInfoResponseBodyData setCustomerName(String customerName) {
            this.customerName = customerName;
            return this;
        }
        public String getCustomerName() {
            return this.customerName;
        }

        public QueryAllActivityInfoResponseBodyData setEmail(String email) {
            this.email = email;
            return this;
        }
        public String getEmail() {
            return this.email;
        }

        public QueryAllActivityInfoResponseBodyData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public QueryAllActivityInfoResponseBodyData setIsVipCustomer(String isVipCustomer) {
            this.isVipCustomer = isVipCustomer;
            return this;
        }
        public String getIsVipCustomer() {
            return this.isVipCustomer;
        }

        public QueryAllActivityInfoResponseBodyData setMobile(String mobile) {
            this.mobile = mobile;
            return this;
        }
        public String getMobile() {
            return this.mobile;
        }

        public QueryAllActivityInfoResponseBodyData setQRCode(String QRCode) {
            this.QRCode = QRCode;
            return this;
        }
        public String getQRCode() {
            return this.QRCode;
        }

        public QueryAllActivityInfoResponseBodyData setReportFields(String reportFields) {
            this.reportFields = reportFields;
            return this;
        }
        public String getReportFields() {
            return this.reportFields;
        }

    }

}
