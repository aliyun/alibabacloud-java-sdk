// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeNetworkMappingsResponseBody extends TeaModel {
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
     * <p>The vSwitch mappings.</p>
     */
    @NameInMap("NetworkMappings")
    public DescribeNetworkMappingsResponseBodyNetworkMappings networkMappings;

    /**
     * <p>The request ID. It is generated and passed through by the POP gateway for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>01A20C92-85F8-8883-9741-74FFCEA51C9B</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call was successful. If the value is false, the gateway maps the Code and Message to an API error.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DescribeNetworkMappingsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeNetworkMappingsResponseBody self = new DescribeNetworkMappingsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeNetworkMappingsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeNetworkMappingsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeNetworkMappingsResponseBody setNetworkMappings(DescribeNetworkMappingsResponseBodyNetworkMappings networkMappings) {
        this.networkMappings = networkMappings;
        return this;
    }
    public DescribeNetworkMappingsResponseBodyNetworkMappings getNetworkMappings() {
        return this.networkMappings;
    }

    public DescribeNetworkMappingsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeNetworkMappingsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping extends TeaModel {
        /**
         * <p>The creation time in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-15T03:37:11Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The error code returned when the mapping is inconsistent, in the format of an i18n error code key. This field is not returned by the current query operation.</p>
         * 
         * <strong>example:</strong>
         * <p>hdr.networkMapping.primaryNetworkNotExist</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The parameters attached to the error code, in JSON string format, used to fill placeholders in the error message. This field is not returned by the current query operation.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;primaryNetworkName&quot;:&quot;vsw-A&quot;}</p>
         */
        @NameInMap("ErrorParams")
        public String errorParams;

        /**
         * <p>The network mapping ID.</p>
         * 
         * <strong>example:</strong>
         * <p>nm-000lzfxh3rh93zxxz39h</p>
         */
        @NameInMap("NetworkMappingId")
        public String networkMappingId;

        /**
         * <p>The infrastructure ID of the primary site. Used for non-cloud disaster recovery.</p>
         * 
         * <strong>example:</strong>
         * <p>is-000ycsaug4umgcaacgmu</p>
         */
        @NameInMap("PrimaryInfrastructureId")
        public String primaryInfrastructureId;

        /**
         * <p>The vSwitch details of the primary site.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;name&quot;:&quot;abc&quot;}</p>
         */
        @NameInMap("PrimaryNetworkDetail")
        public String primaryNetworkDetail;

        /**
         * <p>The vSwitch ID of the primary site.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1fzplnv9tjfhp3nd9</p>
         */
        @NameInMap("PrimaryNetworkId")
        public String primaryNetworkId;

        /**
         * <p>The vSwitch name of the primary site.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-A</p>
         */
        @NameInMap("PrimaryNetworkName")
        public String primaryNetworkName;

        /**
         * <p>The infrastructure ID of the secondary site. Used for non-cloud disaster recovery.</p>
         * 
         * <strong>example:</strong>
         * <p>is-0005jzh1nb1tnjhhjnt1</p>
         */
        @NameInMap("SecondaryInfrastructureId")
        public String secondaryInfrastructureId;

        /**
         * <p>The vSwitch details of the secondary site.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;name&quot;:&quot;abc&quot;}</p>
         */
        @NameInMap("SecondaryNetworkDetail")
        public String secondaryNetworkDetail;

        /**
         * <p>The vSwitch ID of the secondary site.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-j6cqa0wy6k4uqs0eyok</p>
         */
        @NameInMap("SecondaryNetworkId")
        public String secondaryNetworkId;

        /**
         * <p>The vSwitch name of the secondary site.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-B</p>
         */
        @NameInMap("SecondaryNetworkName")
        public String secondaryNetworkName;

        /**
         * <p>The site pair ID.</p>
         * 
         * <strong>example:</strong>
         * <p>s-0007l1j3pd3vpljjlpv3</p>
         */
        @NameInMap("SitePairId")
        public String sitePairId;

        /**
         * <p>The resource mapping type. Valid values:</p>
         * <ul>
         * <li>DR: Production to disaster recovery.</li>
         * <li>DRILL: Production to drill.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DR</p>
         */
        @NameInMap("SiteScopeType")
        public String siteScopeType;

        /**
         * <p>The mapping consistency status. Valid values:</p>
         * <ul>
         * <li>compliant: Consistent.</li>
         * <li>notcompliant: Inconsistent.</li>
         * <li>creating: Creating.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>compliant</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The associated zone mapping ID.</p>
         * 
         * <strong>example:</strong>
         * <p>zm-000000000001</p>
         */
        @NameInMap("ZoneMappingId")
        public String zoneMappingId;

        public static DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping build(java.util.Map<String, ?> map) throws Exception {
            DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping self = new DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping();
            return TeaModel.build(map, self);
        }

        public DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping setErrorParams(String errorParams) {
            this.errorParams = errorParams;
            return this;
        }
        public String getErrorParams() {
            return this.errorParams;
        }

        public DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping setNetworkMappingId(String networkMappingId) {
            this.networkMappingId = networkMappingId;
            return this;
        }
        public String getNetworkMappingId() {
            return this.networkMappingId;
        }

        public DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping setPrimaryInfrastructureId(String primaryInfrastructureId) {
            this.primaryInfrastructureId = primaryInfrastructureId;
            return this;
        }
        public String getPrimaryInfrastructureId() {
            return this.primaryInfrastructureId;
        }

        public DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping setPrimaryNetworkDetail(String primaryNetworkDetail) {
            this.primaryNetworkDetail = primaryNetworkDetail;
            return this;
        }
        public String getPrimaryNetworkDetail() {
            return this.primaryNetworkDetail;
        }

        public DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping setPrimaryNetworkId(String primaryNetworkId) {
            this.primaryNetworkId = primaryNetworkId;
            return this;
        }
        public String getPrimaryNetworkId() {
            return this.primaryNetworkId;
        }

        public DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping setPrimaryNetworkName(String primaryNetworkName) {
            this.primaryNetworkName = primaryNetworkName;
            return this;
        }
        public String getPrimaryNetworkName() {
            return this.primaryNetworkName;
        }

        public DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping setSecondaryInfrastructureId(String secondaryInfrastructureId) {
            this.secondaryInfrastructureId = secondaryInfrastructureId;
            return this;
        }
        public String getSecondaryInfrastructureId() {
            return this.secondaryInfrastructureId;
        }

        public DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping setSecondaryNetworkDetail(String secondaryNetworkDetail) {
            this.secondaryNetworkDetail = secondaryNetworkDetail;
            return this;
        }
        public String getSecondaryNetworkDetail() {
            return this.secondaryNetworkDetail;
        }

        public DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping setSecondaryNetworkId(String secondaryNetworkId) {
            this.secondaryNetworkId = secondaryNetworkId;
            return this;
        }
        public String getSecondaryNetworkId() {
            return this.secondaryNetworkId;
        }

        public DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping setSecondaryNetworkName(String secondaryNetworkName) {
            this.secondaryNetworkName = secondaryNetworkName;
            return this;
        }
        public String getSecondaryNetworkName() {
            return this.secondaryNetworkName;
        }

        public DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping setSitePairId(String sitePairId) {
            this.sitePairId = sitePairId;
            return this;
        }
        public String getSitePairId() {
            return this.sitePairId;
        }

        public DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping setSiteScopeType(String siteScopeType) {
            this.siteScopeType = siteScopeType;
            return this;
        }
        public String getSiteScopeType() {
            return this.siteScopeType;
        }

        public DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping setZoneMappingId(String zoneMappingId) {
            this.zoneMappingId = zoneMappingId;
            return this;
        }
        public String getZoneMappingId() {
            return this.zoneMappingId;
        }

    }

    public static class DescribeNetworkMappingsResponseBodyNetworkMappings extends TeaModel {
        /**
         * <p>The list of vSwitch mappings.</p>
         */
        @NameInMap("NetworkMapping")
        public java.util.List<DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping> networkMapping;

        public static DescribeNetworkMappingsResponseBodyNetworkMappings build(java.util.Map<String, ?> map) throws Exception {
            DescribeNetworkMappingsResponseBodyNetworkMappings self = new DescribeNetworkMappingsResponseBodyNetworkMappings();
            return TeaModel.build(map, self);
        }

        public DescribeNetworkMappingsResponseBodyNetworkMappings setNetworkMapping(java.util.List<DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping> networkMapping) {
            this.networkMapping = networkMapping;
            return this;
        }
        public java.util.List<DescribeNetworkMappingsResponseBodyNetworkMappingsNetworkMapping> getNetworkMapping() {
            return this.networkMapping;
        }

    }

}
