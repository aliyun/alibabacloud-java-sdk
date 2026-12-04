// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20211001.models;

import com.aliyun.tea.*;

public class DescribeCommonLogFieldsResponseBody extends TeaModel {
    /**
     * <p>The list of log fields.</p>
     */
    @NameInMap("LogFieldList")
    public java.util.List<DescribeCommonLogFieldsResponseBodyLogFieldList> logFieldList;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>AB0775EB-2594-598A-97E1-51B1*******</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of log fields.</p>
     * 
     * <strong>example:</strong>
     * <p>6</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static DescribeCommonLogFieldsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeCommonLogFieldsResponseBody self = new DescribeCommonLogFieldsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeCommonLogFieldsResponseBody setLogFieldList(java.util.List<DescribeCommonLogFieldsResponseBodyLogFieldList> logFieldList) {
        this.logFieldList = logFieldList;
        return this;
    }
    public java.util.List<DescribeCommonLogFieldsResponseBodyLogFieldList> getLogFieldList() {
        return this.logFieldList;
    }

    public DescribeCommonLogFieldsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeCommonLogFieldsResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeCommonLogFieldsResponseBodyLogFieldList extends TeaModel {
        /**
         * <p>Indicates whether the log field is a default field.</p>
         * <ul>
         * <li><strong>true</strong>: The log field is a default field.</li>
         * <li><strong>false</strong>: The log field is not a default field.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsDefault")
        public Boolean isDefault;

        /**
         * <p>Specifies whether the log field is required.</p>
         * <ul>
         * <li><strong>true</strong>: The log field is required.</li>
         * <li><strong>false</strong>: The log field is not required.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsRequired")
        public Boolean isRequired;

        /**
         * <p>The log field.</p>
         * <blockquote>
         * <p>For more information about the meanings of specific log fields, see the <strong>WAF official documentation</strong> (<a href="https://www.alibabacloud.com/help/en/waf/web-application-firewall-3-0/user-guide/fields-in-logs"><strong>Log field descriptions</strong></a>).</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>final_action</p>
         */
        @NameInMap("LogKey")
        public String logKey;

        /**
         * <p>The status of the log field. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: offline.</li>
         * <li><strong>1</strong>: online or in use.</li>
         * <li><strong>2</strong>: pending offline.</li>
         * <li><strong>3</strong>: pending online.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("LogKeyStatus")
        public Integer logKeyStatus;

        /**
         * <p>The status of the log field. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: offline.</li>
         * <li><strong>1</strong>: online or in use.</li>
         * <li><strong>2</strong>: pending offline.</li>
         * <li><strong>3</strong>: pending online.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Status")
        @Deprecated
        public Boolean status;

        public static DescribeCommonLogFieldsResponseBodyLogFieldList build(java.util.Map<String, ?> map) throws Exception {
            DescribeCommonLogFieldsResponseBodyLogFieldList self = new DescribeCommonLogFieldsResponseBodyLogFieldList();
            return TeaModel.build(map, self);
        }

        public DescribeCommonLogFieldsResponseBodyLogFieldList setIsDefault(Boolean isDefault) {
            this.isDefault = isDefault;
            return this;
        }
        public Boolean getIsDefault() {
            return this.isDefault;
        }

        public DescribeCommonLogFieldsResponseBodyLogFieldList setIsRequired(Boolean isRequired) {
            this.isRequired = isRequired;
            return this;
        }
        public Boolean getIsRequired() {
            return this.isRequired;
        }

        public DescribeCommonLogFieldsResponseBodyLogFieldList setLogKey(String logKey) {
            this.logKey = logKey;
            return this;
        }
        public String getLogKey() {
            return this.logKey;
        }

        public DescribeCommonLogFieldsResponseBodyLogFieldList setLogKeyStatus(Integer logKeyStatus) {
            this.logKeyStatus = logKeyStatus;
            return this;
        }
        public Integer getLogKeyStatus() {
            return this.logKeyStatus;
        }

        @Deprecated
        public DescribeCommonLogFieldsResponseBodyLogFieldList setStatus(Boolean status) {
            this.status = status;
            return this;
        }
        public Boolean getStatus() {
            return this.status;
        }

    }

}
