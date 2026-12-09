// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeZoneMappingsResponseBody extends TeaModel {
    /**
     * <p>The return code. The value is 200 for a successful call, or a numeric string corresponding to the error code for a failed call.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The return message. The value is successful for a successful call, or the error description for a failed call.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID. The ID is generated and passed through by the POP gateway for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>01A20C92-85F8-8883-9741-74FFCEA51C9B</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call is successful. If the value is false, the gateway maps the response to an API error based on the Code and Message values.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The zone mappings.</p>
     */
    @NameInMap("ZoneMappings")
    public DescribeZoneMappingsResponseBodyZoneMappings zoneMappings;

    public static DescribeZoneMappingsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeZoneMappingsResponseBody self = new DescribeZoneMappingsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeZoneMappingsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeZoneMappingsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeZoneMappingsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeZoneMappingsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DescribeZoneMappingsResponseBody setZoneMappings(DescribeZoneMappingsResponseBodyZoneMappings zoneMappings) {
        this.zoneMappings = zoneMappings;
        return this;
    }
    public DescribeZoneMappingsResponseBodyZoneMappings getZoneMappings() {
        return this.zoneMappings;
    }

    public static class DescribeZoneMappingsResponseBodyZoneMappingsZoneMapping extends TeaModel {
        /**
         * <p>The creation time in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-15T03:37:11Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The ID of the infrastructure at the production site. Used for non-cloud disaster recovery.</p>
         * 
         * <strong>example:</strong>
         * <p>is-000ycsaug4umgcaacgmu</p>
         */
        @NameInMap("PrimaryInfrastructureId")
        public String primaryInfrastructureId;

        /**
         * <p>The region of the production site.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("PrimaryRegionId")
        public String primaryRegionId;

        /**
         * <p>The zone ID of the production site.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hongkong-d</p>
         */
        @NameInMap("PrimaryZoneId")
        public String primaryZoneId;

        /**
         * <p>The zone name of the production site.</p>
         * 
         * <strong>example:</strong>
         * <p>China North 3 Zone A</p>
         */
        @NameInMap("PrimaryZoneName")
        public String primaryZoneName;

        /**
         * <p>The ID of the infrastructure at the disaster recovery site. Used for non-cloud disaster recovery.</p>
         * 
         * <strong>example:</strong>
         * <p>is-0005jzh1nb1tnjhhjnt1</p>
         */
        @NameInMap("SecondaryInfrastructureId")
        public String secondaryInfrastructureId;

        /**
         * <p>The region of the disaster recovery site.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("SecondaryRegionId")
        public String secondaryRegionId;

        /**
         * <p>The zone ID of the disaster recovery site.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hongkong-c</p>
         */
        @NameInMap("SecondaryZoneId")
        public String secondaryZoneId;

        /**
         * <p>The zone name of the disaster recovery site.</p>
         * 
         * <strong>example:</strong>
         * <p>Hong Kong Zone B</p>
         */
        @NameInMap("SecondaryZoneName")
        public String secondaryZoneName;

        /**
         * <p>The ID of the site pair.</p>
         * 
         * <strong>example:</strong>
         * <p>s-0007l1j3pd3vpljjlpv3</p>
         */
        @NameInMap("SitePairId")
        public String sitePairId;

        /**
         * <p>An unused reserved field. The value is always false.</p>
         */
        @NameInMap("WillCreate")
        public Boolean willCreate;

        /**
         * <p>The ID of the zone mapping.</p>
         * 
         * <strong>example:</strong>
         * <p>zm-000zdtbvh5vnhdbbdhnv</p>
         */
        @NameInMap("ZoneMappingId")
        public String zoneMappingId;

        public static DescribeZoneMappingsResponseBodyZoneMappingsZoneMapping build(java.util.Map<String, ?> map) throws Exception {
            DescribeZoneMappingsResponseBodyZoneMappingsZoneMapping self = new DescribeZoneMappingsResponseBodyZoneMappingsZoneMapping();
            return TeaModel.build(map, self);
        }

        public DescribeZoneMappingsResponseBodyZoneMappingsZoneMapping setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public DescribeZoneMappingsResponseBodyZoneMappingsZoneMapping setPrimaryInfrastructureId(String primaryInfrastructureId) {
            this.primaryInfrastructureId = primaryInfrastructureId;
            return this;
        }
        public String getPrimaryInfrastructureId() {
            return this.primaryInfrastructureId;
        }

        public DescribeZoneMappingsResponseBodyZoneMappingsZoneMapping setPrimaryRegionId(String primaryRegionId) {
            this.primaryRegionId = primaryRegionId;
            return this;
        }
        public String getPrimaryRegionId() {
            return this.primaryRegionId;
        }

        public DescribeZoneMappingsResponseBodyZoneMappingsZoneMapping setPrimaryZoneId(String primaryZoneId) {
            this.primaryZoneId = primaryZoneId;
            return this;
        }
        public String getPrimaryZoneId() {
            return this.primaryZoneId;
        }

        public DescribeZoneMappingsResponseBodyZoneMappingsZoneMapping setPrimaryZoneName(String primaryZoneName) {
            this.primaryZoneName = primaryZoneName;
            return this;
        }
        public String getPrimaryZoneName() {
            return this.primaryZoneName;
        }

        public DescribeZoneMappingsResponseBodyZoneMappingsZoneMapping setSecondaryInfrastructureId(String secondaryInfrastructureId) {
            this.secondaryInfrastructureId = secondaryInfrastructureId;
            return this;
        }
        public String getSecondaryInfrastructureId() {
            return this.secondaryInfrastructureId;
        }

        public DescribeZoneMappingsResponseBodyZoneMappingsZoneMapping setSecondaryRegionId(String secondaryRegionId) {
            this.secondaryRegionId = secondaryRegionId;
            return this;
        }
        public String getSecondaryRegionId() {
            return this.secondaryRegionId;
        }

        public DescribeZoneMappingsResponseBodyZoneMappingsZoneMapping setSecondaryZoneId(String secondaryZoneId) {
            this.secondaryZoneId = secondaryZoneId;
            return this;
        }
        public String getSecondaryZoneId() {
            return this.secondaryZoneId;
        }

        public DescribeZoneMappingsResponseBodyZoneMappingsZoneMapping setSecondaryZoneName(String secondaryZoneName) {
            this.secondaryZoneName = secondaryZoneName;
            return this;
        }
        public String getSecondaryZoneName() {
            return this.secondaryZoneName;
        }

        public DescribeZoneMappingsResponseBodyZoneMappingsZoneMapping setSitePairId(String sitePairId) {
            this.sitePairId = sitePairId;
            return this;
        }
        public String getSitePairId() {
            return this.sitePairId;
        }

        public DescribeZoneMappingsResponseBodyZoneMappingsZoneMapping setWillCreate(Boolean willCreate) {
            this.willCreate = willCreate;
            return this;
        }
        public Boolean getWillCreate() {
            return this.willCreate;
        }

        public DescribeZoneMappingsResponseBodyZoneMappingsZoneMapping setZoneMappingId(String zoneMappingId) {
            this.zoneMappingId = zoneMappingId;
            return this;
        }
        public String getZoneMappingId() {
            return this.zoneMappingId;
        }

    }

    public static class DescribeZoneMappingsResponseBodyZoneMappings extends TeaModel {
        /**
         * <p>The list of zone mappings.</p>
         */
        @NameInMap("ZoneMapping")
        public java.util.List<DescribeZoneMappingsResponseBodyZoneMappingsZoneMapping> zoneMapping;

        public static DescribeZoneMappingsResponseBodyZoneMappings build(java.util.Map<String, ?> map) throws Exception {
            DescribeZoneMappingsResponseBodyZoneMappings self = new DescribeZoneMappingsResponseBodyZoneMappings();
            return TeaModel.build(map, self);
        }

        public DescribeZoneMappingsResponseBodyZoneMappings setZoneMapping(java.util.List<DescribeZoneMappingsResponseBodyZoneMappingsZoneMapping> zoneMapping) {
            this.zoneMapping = zoneMapping;
            return this;
        }
        public java.util.List<DescribeZoneMappingsResponseBodyZoneMappingsZoneMapping> getZoneMapping() {
            return this.zoneMapping;
        }

    }

}
