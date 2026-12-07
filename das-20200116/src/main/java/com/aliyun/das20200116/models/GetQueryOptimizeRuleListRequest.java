// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.das20200116.models;

import com.aliyun.tea.*;

public class GetQueryOptimizeRuleListRequest extends TeaModel {
    /**
     * <p>The database engine. Valid values:</p>
     * <ul>
     * <li><strong>MySQL</strong></li>
     * <li><strong>PolarDBMySQL</strong></li>
     * <li><strong>PostgreSQL</strong></li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>MySQL</p>
     */
    @NameInMap("Engine")
    public String engine;

    /**
     * <p>The instance IDs. Separate multiple instance IDs with commas (,).</p>
     * 
     * <strong>example:</strong>
     * <p>rm-2ze8g2am97624****</p>
     */
    @NameInMap("InstanceIds")
    public String instanceIds;

    /**
     * <p>The region where the instance resides. Valid values:</p>
     * <ul>
     * <li><strong>cn-china</strong>: the Chinese mainland.</li>
     * <li><strong>cn-hongkong</strong>: Hong Kong (China).</li>
     * <li><strong>ap-southeast-1</strong>: Singapore.</li>
     * </ul>
     * <p>This parameter is valid only when the <strong>InstanceIds</strong> request parameter is empty. If the <strong>InstanceIds</strong> request parameter is empty, data is retrieved based on the region specified by the <strong>Region</strong> parameter, and the default region is <strong>cn-china</strong>. If the <strong>InstanceIds</strong> request parameter is not empty, data is retrieved based on the region of the first instance specified in <strong>InstanceIds</strong>, regardless of the <strong>Region</strong> parameter.</p>
     * <blockquote>
     * <p>For instances created in regions in the Chinese mainland, set this parameter to <strong>cn-china</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cn-china</p>
     */
    @NameInMap("Region")
    public String region;

    /**
     * <p>The reserved parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("TagNames")
    public String tagNames;

    public static GetQueryOptimizeRuleListRequest build(java.util.Map<String, ?> map) throws Exception {
        GetQueryOptimizeRuleListRequest self = new GetQueryOptimizeRuleListRequest();
        return TeaModel.build(map, self);
    }

    public GetQueryOptimizeRuleListRequest setEngine(String engine) {
        this.engine = engine;
        return this;
    }
    public String getEngine() {
        return this.engine;
    }

    public GetQueryOptimizeRuleListRequest setInstanceIds(String instanceIds) {
        this.instanceIds = instanceIds;
        return this;
    }
    public String getInstanceIds() {
        return this.instanceIds;
    }

    public GetQueryOptimizeRuleListRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public GetQueryOptimizeRuleListRequest setTagNames(String tagNames) {
        this.tagNames = tagNames;
        return this;
    }
    public String getTagNames() {
        return this.tagNames;
    }

}
