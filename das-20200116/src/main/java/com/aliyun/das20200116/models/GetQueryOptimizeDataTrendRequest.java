// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.das20200116.models;

import com.aliyun.tea.*;

public class GetQueryOptimizeDataTrendRequest extends TeaModel {
    /**
     * <p>The end time of the query. Specify the time in the UNIX timestamp format. Unit: milliseconds.</p>
     * <blockquote>
     * <p>The end time must be later than the start time. The latest queryable data is up to 00:00:00 on the current day.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1643040000000</p>
     */
    @NameInMap("End")
    public String end;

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
     * <p>The IDs of the instances. Separate multiple instance IDs with commas (,).</p>
     * 
     * <strong>example:</strong>
     * <p>rm-2ze8g2am97624****</p>
     */
    @NameInMap("InstanceIds")
    public String instanceIds;

    /**
     * <p>The region where the instances reside. Valid values:</p>
     * <ul>
     * <li><strong>cn-china</strong>: the Chinese mainland.</li>
     * <li><strong>cn-hongkong</strong>: Hong Kong (China).</li>
     * <li><strong>ap-southeast-1</strong>: Singapore.</li>
     * </ul>
     * <p>This parameter takes effect only when the <strong>InstanceIds</strong> request parameter is left empty. If the <strong>InstanceIds</strong> request parameter is left empty, data is retrieved based on the region specified by the <strong>Region</strong> parameter, and the default region is <strong>cn-china</strong>. If the <strong>InstanceIds</strong> request parameter is not empty, data is retrieved based on the region of the first instance specified in <strong>InstanceIds</strong>, regardless of whether the <strong>Region</strong> parameter is specified.</p>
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
     * <p>The start time of the query. Specify the time in the UNIX timestamp format. Unit: milliseconds.</p>
     * <blockquote>
     * <p>The start time cannot be more than two months earlier than the current time.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1642435200000</p>
     */
    @NameInMap("Start")
    public String start;

    /**
     * <p>The reserved parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("TagNames")
    public String tagNames;

    public static GetQueryOptimizeDataTrendRequest build(java.util.Map<String, ?> map) throws Exception {
        GetQueryOptimizeDataTrendRequest self = new GetQueryOptimizeDataTrendRequest();
        return TeaModel.build(map, self);
    }

    public GetQueryOptimizeDataTrendRequest setEnd(String end) {
        this.end = end;
        return this;
    }
    public String getEnd() {
        return this.end;
    }

    public GetQueryOptimizeDataTrendRequest setEngine(String engine) {
        this.engine = engine;
        return this;
    }
    public String getEngine() {
        return this.engine;
    }

    public GetQueryOptimizeDataTrendRequest setInstanceIds(String instanceIds) {
        this.instanceIds = instanceIds;
        return this;
    }
    public String getInstanceIds() {
        return this.instanceIds;
    }

    public GetQueryOptimizeDataTrendRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public GetQueryOptimizeDataTrendRequest setStart(String start) {
        this.start = start;
        return this;
    }
    public String getStart() {
        return this.start;
    }

    public GetQueryOptimizeDataTrendRequest setTagNames(String tagNames) {
        this.tagNames = tagNames;
        return this;
    }
    public String getTagNames() {
        return this.tagNames;
    }

}
