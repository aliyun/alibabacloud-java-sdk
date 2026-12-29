// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20220616.models;

import com.aliyun.tea.*;

public class DescribeDataSourceParametersRequest extends TeaModel {
    /**
     * <p>The multi-cloud code.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>hcloud</p>
     */
    @NameInMap("CloudCode")
    public String cloudCode;

    /**
     * <p>The type of the connected data source. Valid values:</p>
     * <ul>
     * <li><strong>ckafka</strong>: Tencent Cloud CKafka. </li>
     * <li><strong>obs</strong>: Huawei Cloud OBS. </li>
     * <li><strong>wafApi</strong>: Tencent Cloud WAF attack log download API.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>obs</p>
     */
    @NameInMap("DataSourceType")
    public String dataSourceType;

    /**
     * <p>The region of the data management center for Threat Analysis. Select the region of the management center based on the region of your assets. Valid values:</p>
     * <ul>
     * <li>cn-hangzhou: Assets are located in the Chinese mainland and Hong Kong (China).</li>
     * <li>ap-southeast-1: Assets are located outside China.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static DescribeDataSourceParametersRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeDataSourceParametersRequest self = new DescribeDataSourceParametersRequest();
        return TeaModel.build(map, self);
    }

    public DescribeDataSourceParametersRequest setCloudCode(String cloudCode) {
        this.cloudCode = cloudCode;
        return this;
    }
    public String getCloudCode() {
        return this.cloudCode;
    }

    public DescribeDataSourceParametersRequest setDataSourceType(String dataSourceType) {
        this.dataSourceType = dataSourceType;
        return this;
    }
    public String getDataSourceType() {
        return this.dataSourceType;
    }

    public DescribeDataSourceParametersRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
