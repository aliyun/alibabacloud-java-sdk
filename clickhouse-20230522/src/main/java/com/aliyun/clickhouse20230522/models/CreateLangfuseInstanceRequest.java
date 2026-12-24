// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.clickhouse20230522.models;

import com.aliyun.tea.*;

public class CreateLangfuseInstanceRequest extends TeaModel {
    /**
     * <p>The ID of the ApsaraDB for ClickHouse instance. Both ApsaraDB for ClickHouse Community Edition and Enterprise Edition are supported.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cc-****</p>
     */
    @NameInMap("ClickHouseInstanceId")
    public String clickHouseInstanceId;

    /**
     * <p>The type of the ApsaraDB for ClickHouse instance. Both ApsaraDB for ClickHouse Community Edition and Enterprise Edition are supported.</p>
     * 
     * <strong>example:</strong>
     * <p>enterprise</p>
     */
    @NameInMap("ClickHouseInstanceType")
    public String clickHouseInstanceType;

    /**
     * <p>The idempotence parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>E3872AD5-EC4A-45F8-B445-F*******</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>可选。显式传入时使用完整列表，未传时继承源ClickHouse实例拓扑。支持1至3个不同可用区，每区恰好一个交换机。所有交换机必须属于源ClickHouse实例的VPC及指定可用区，允许与源实例跨可用区。</p>
     */
    @NameInMap("MultiZone")
    public java.util.List<CreateLangfuseInstanceRequestMultiZone> multiZone;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static CreateLangfuseInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateLangfuseInstanceRequest self = new CreateLangfuseInstanceRequest();
        return TeaModel.build(map, self);
    }

    public CreateLangfuseInstanceRequest setClickHouseInstanceId(String clickHouseInstanceId) {
        this.clickHouseInstanceId = clickHouseInstanceId;
        return this;
    }
    public String getClickHouseInstanceId() {
        return this.clickHouseInstanceId;
    }

    public CreateLangfuseInstanceRequest setClickHouseInstanceType(String clickHouseInstanceType) {
        this.clickHouseInstanceType = clickHouseInstanceType;
        return this;
    }
    public String getClickHouseInstanceType() {
        return this.clickHouseInstanceType;
    }

    public CreateLangfuseInstanceRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateLangfuseInstanceRequest setMultiZone(java.util.List<CreateLangfuseInstanceRequestMultiZone> multiZone) {
        this.multiZone = multiZone;
        return this;
    }
    public java.util.List<CreateLangfuseInstanceRequestMultiZone> getMultiZone() {
        return this.multiZone;
    }

    public CreateLangfuseInstanceRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public static class CreateLangfuseInstanceRequestMultiZone extends TeaModel {
        /**
         * <p>该可用区的交换机ID列表，仅支持一个交换机；交换机必须属于源ClickHouse实例的VPC及指定可用区。</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;vsw-bp17twg9b01cjz4nw2uyh&quot;]</p>
         */
        @NameInMap("VSwitchIds")
        public java.util.List<String> vSwitchIds;

        /**
         * <strong>example:</strong>
         * <p>cn-hangzhou-h</p>
         */
        @NameInMap("ZoneId")
        public String zoneId;

        public static CreateLangfuseInstanceRequestMultiZone build(java.util.Map<String, ?> map) throws Exception {
            CreateLangfuseInstanceRequestMultiZone self = new CreateLangfuseInstanceRequestMultiZone();
            return TeaModel.build(map, self);
        }

        public CreateLangfuseInstanceRequestMultiZone setVSwitchIds(java.util.List<String> vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public java.util.List<String> getVSwitchIds() {
            return this.vSwitchIds;
        }

        public CreateLangfuseInstanceRequestMultiZone setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

}
