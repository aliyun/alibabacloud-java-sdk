// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.clickhouse20230522.models;

import com.aliyun.tea.*;

public class CreateLangfuseInstanceShrinkRequest extends TeaModel {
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
    public String multiZoneShrink;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static CreateLangfuseInstanceShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateLangfuseInstanceShrinkRequest self = new CreateLangfuseInstanceShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateLangfuseInstanceShrinkRequest setClickHouseInstanceId(String clickHouseInstanceId) {
        this.clickHouseInstanceId = clickHouseInstanceId;
        return this;
    }
    public String getClickHouseInstanceId() {
        return this.clickHouseInstanceId;
    }

    public CreateLangfuseInstanceShrinkRequest setClickHouseInstanceType(String clickHouseInstanceType) {
        this.clickHouseInstanceType = clickHouseInstanceType;
        return this;
    }
    public String getClickHouseInstanceType() {
        return this.clickHouseInstanceType;
    }

    public CreateLangfuseInstanceShrinkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateLangfuseInstanceShrinkRequest setMultiZoneShrink(String multiZoneShrink) {
        this.multiZoneShrink = multiZoneShrink;
        return this;
    }
    public String getMultiZoneShrink() {
        return this.multiZoneShrink;
    }

    public CreateLangfuseInstanceShrinkRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
