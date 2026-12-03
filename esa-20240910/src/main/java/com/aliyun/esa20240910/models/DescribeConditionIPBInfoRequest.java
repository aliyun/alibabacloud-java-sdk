// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class DescribeConditionIPBInfoRequest extends TeaModel {
    /**
     * <p>The configuration ID. Valid values:</p>
     * <ul>
     * <li>condition_country_config_cn: a mapping list of Chinese country names and their corresponding codes</li>
     * <li>condition_country_config_en: a mapping list of English country names and their corresponding codes</li>
     * <li>esa_condition_subdivision_1_config_cn: a mapping list of Chinese region (first-level administrative division) names and their corresponding codes</li>
     * <li>esa_condition_subdivision_1_config_en: a mapping list of English region (first-level administrative division) names and their corresponding codes</li>
     * <li>esa_condition_isp_config_cn: a mapping list of Chinese ISP names and their corresponding codes</li>
     * <li>esa_condition_isp_config_en: a mapping list of English ISP names and their corresponding codes</li>
     * <li>esa_condition_lb_region_config_cn: a mapping list of Chinese load balancing region names and their corresponding codes</li>
     * <li>esa_condition_lb_region_config_en: a mapping list of English load balancing region names and their corresponding codes</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>condition_country_config_cn</p>
     */
    @NameInMap("DataId")
    public String dataId;

    public static DescribeConditionIPBInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeConditionIPBInfoRequest self = new DescribeConditionIPBInfoRequest();
        return TeaModel.build(map, self);
    }

    public DescribeConditionIPBInfoRequest setDataId(String dataId) {
        this.dataId = dataId;
        return this;
    }
    public String getDataId() {
        return this.dataId;
    }

}
