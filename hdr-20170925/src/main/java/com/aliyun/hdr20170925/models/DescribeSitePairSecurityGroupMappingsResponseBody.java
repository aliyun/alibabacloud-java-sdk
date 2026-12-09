// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeSitePairSecurityGroupMappingsResponseBody extends TeaModel {
    /**
     * <p>The return code. The value is 200 if the call is successful, or a numeric string corresponding to the error code if the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The return message. The value is successful if the call is successful, or the error description if the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID. It is generated and passed through by the POP gateway for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>01A20C92-85F8-8883-9741-74FFCEA51C9B</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The security group mappings.</p>
     */
    @NameInMap("SecurityGroupMappings")
    public DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappings securityGroupMappings;

    /**
     * <p>Indicates whether the call was successful. If the value is false, the gateway maps the response to an API error based on the Code and Message.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DescribeSitePairSecurityGroupMappingsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSitePairSecurityGroupMappingsResponseBody self = new DescribeSitePairSecurityGroupMappingsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSitePairSecurityGroupMappingsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeSitePairSecurityGroupMappingsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeSitePairSecurityGroupMappingsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeSitePairSecurityGroupMappingsResponseBody setSecurityGroupMappings(DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappings securityGroupMappings) {
        this.securityGroupMappings = securityGroupMappings;
        return this;
    }
    public DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappings getSecurityGroupMappings() {
        return this.securityGroupMappings;
    }

    public DescribeSitePairSecurityGroupMappingsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping extends TeaModel {
        /**
         * <p>Specifies whether to automatically synchronize security group rules. If the value is true, changes to the rules at the primary site are automatically synchronized to the secondary site. Only the synchronization direction from the primary site to the secondary site is supported.</p>
         */
        @NameInMap("AutoSyncRule")
        public Boolean autoSyncRule;

        /**
         * <p>The creation time in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-15T03:37:11Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The error code returned when the mapping is inconsistent. The value is an i18n error code key. This field is not returned by the current query operation.</p>
         * 
         * <strong>example:</strong>
         * <p>hdr.securityGroupMapping.primarySecurityGroupNotExist</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The parameters attached to the error code, in JSON string format, used to fill placeholders in the error message. This field is not returned by the current query operation.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;primarySecurityGroupName&quot;:&quot;sg-A&quot;}</p>
         */
        @NameInMap("ErrorParams")
        public String errorParams;

        /**
         * <p>The ID of the primary site infrastructure. Used for non-cloud disaster recovery.</p>
         * 
         * <strong>example:</strong>
         * <p>is-000ycsaug4umgcaacgmu</p>
         */
        @NameInMap("PrimaryInfrastructureId")
        public String primaryInfrastructureId;

        /**
         * <p>The details of the primary site security group.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;name&quot;:&quot;abc&quot;}</p>
         */
        @NameInMap("PrimarySecurityGroupDetail")
        public String primarySecurityGroupDetail;

        /**
         * <p>The ID of the primary site security group.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp11lb79hvf513bp9z</p>
         */
        @NameInMap("PrimarySecurityGroupId")
        public String primarySecurityGroupId;

        /**
         * <p>The name of the primary site security group.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-A</p>
         */
        @NameInMap("PrimarySecurityGroupName")
        public String primarySecurityGroupName;

        /**
         * <p>The ID of the secondary site infrastructure. Used for non-cloud disaster recovery.</p>
         * 
         * <strong>example:</strong>
         * <p>is-0005jzh1nb1tnjhhjnt1</p>
         */
        @NameInMap("SecondaryInfrastructureId")
        public String secondaryInfrastructureId;

        /**
         * <p>The details of the secondary site security group.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;name&quot;:&quot;abc&quot;}</p>
         */
        @NameInMap("SecondarySecurityGroupDetail")
        public String secondarySecurityGroupDetail;

        /**
         * <p>The ID of the secondary site security group.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-j6ccwmiks6qgcem0ka</p>
         */
        @NameInMap("SecondarySecurityGroupId")
        public String secondarySecurityGroupId;

        /**
         * <p>The name of the secondary site security group.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-B</p>
         */
        @NameInMap("SecondarySecurityGroupName")
        public String secondarySecurityGroupName;

        /**
         * <p>The ID of the security group mapping.</p>
         * 
         * <strong>example:</strong>
         * <p>nm-000s6m4oayoga6446ago</p>
         */
        @NameInMap("SecurityGroupMappingId")
        public String securityGroupMappingId;

        /**
         * <p>The ID of the site pair.</p>
         * 
         * <strong>example:</strong>
         * <p>s-0007l1j3pd3vpljjlpv3</p>
         */
        @NameInMap("SitePairId")
        public String sitePairId;

        /**
         * <p>The resource mapping type. Valid values: DR: production to disaster recovery, and DRILL: production to drill.</p>
         * 
         * <strong>example:</strong>
         * <p>DR</p>
         */
        @NameInMap("SiteScopeType")
        public String siteScopeType;

        /**
         * <p>The consistency status of the mapping. Valid values: compliant: consistent, notcompliant: inconsistent, and creating: creating.</p>
         * 
         * <strong>example:</strong>
         * <p>compliant</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping build(java.util.Map<String, ?> map) throws Exception {
            DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping self = new DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping();
            return TeaModel.build(map, self);
        }

        public DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping setAutoSyncRule(Boolean autoSyncRule) {
            this.autoSyncRule = autoSyncRule;
            return this;
        }
        public Boolean getAutoSyncRule() {
            return this.autoSyncRule;
        }

        public DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping setErrorParams(String errorParams) {
            this.errorParams = errorParams;
            return this;
        }
        public String getErrorParams() {
            return this.errorParams;
        }

        public DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping setPrimaryInfrastructureId(String primaryInfrastructureId) {
            this.primaryInfrastructureId = primaryInfrastructureId;
            return this;
        }
        public String getPrimaryInfrastructureId() {
            return this.primaryInfrastructureId;
        }

        public DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping setPrimarySecurityGroupDetail(String primarySecurityGroupDetail) {
            this.primarySecurityGroupDetail = primarySecurityGroupDetail;
            return this;
        }
        public String getPrimarySecurityGroupDetail() {
            return this.primarySecurityGroupDetail;
        }

        public DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping setPrimarySecurityGroupId(String primarySecurityGroupId) {
            this.primarySecurityGroupId = primarySecurityGroupId;
            return this;
        }
        public String getPrimarySecurityGroupId() {
            return this.primarySecurityGroupId;
        }

        public DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping setPrimarySecurityGroupName(String primarySecurityGroupName) {
            this.primarySecurityGroupName = primarySecurityGroupName;
            return this;
        }
        public String getPrimarySecurityGroupName() {
            return this.primarySecurityGroupName;
        }

        public DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping setSecondaryInfrastructureId(String secondaryInfrastructureId) {
            this.secondaryInfrastructureId = secondaryInfrastructureId;
            return this;
        }
        public String getSecondaryInfrastructureId() {
            return this.secondaryInfrastructureId;
        }

        public DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping setSecondarySecurityGroupDetail(String secondarySecurityGroupDetail) {
            this.secondarySecurityGroupDetail = secondarySecurityGroupDetail;
            return this;
        }
        public String getSecondarySecurityGroupDetail() {
            return this.secondarySecurityGroupDetail;
        }

        public DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping setSecondarySecurityGroupId(String secondarySecurityGroupId) {
            this.secondarySecurityGroupId = secondarySecurityGroupId;
            return this;
        }
        public String getSecondarySecurityGroupId() {
            return this.secondarySecurityGroupId;
        }

        public DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping setSecondarySecurityGroupName(String secondarySecurityGroupName) {
            this.secondarySecurityGroupName = secondarySecurityGroupName;
            return this;
        }
        public String getSecondarySecurityGroupName() {
            return this.secondarySecurityGroupName;
        }

        public DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping setSecurityGroupMappingId(String securityGroupMappingId) {
            this.securityGroupMappingId = securityGroupMappingId;
            return this;
        }
        public String getSecurityGroupMappingId() {
            return this.securityGroupMappingId;
        }

        public DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping setSitePairId(String sitePairId) {
            this.sitePairId = sitePairId;
            return this;
        }
        public String getSitePairId() {
            return this.sitePairId;
        }

        public DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping setSiteScopeType(String siteScopeType) {
            this.siteScopeType = siteScopeType;
            return this;
        }
        public String getSiteScopeType() {
            return this.siteScopeType;
        }

        public DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappings extends TeaModel {
        /**
         * <p>The list of security group mappings.</p>
         */
        @NameInMap("SecurityGroupMapping")
        public java.util.List<DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping> securityGroupMapping;

        public static DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappings build(java.util.Map<String, ?> map) throws Exception {
            DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappings self = new DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappings();
            return TeaModel.build(map, self);
        }

        public DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappings setSecurityGroupMapping(java.util.List<DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping> securityGroupMapping) {
            this.securityGroupMapping = securityGroupMapping;
            return this;
        }
        public java.util.List<DescribeSitePairSecurityGroupMappingsResponseBodySecurityGroupMappingsSecurityGroupMapping> getSecurityGroupMapping() {
            return this.securityGroupMapping;
        }

    }

}
