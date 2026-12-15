// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class Chart extends TeaModel {
    /**
     * <p>action</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *   &quot;type&quot;: &quot;drilldown&quot;,
     *   &quot;openLogstore&quot;: {
     *     &quot;logstore&quot;: &quot;nginx-access-log&quot;,
     *     &quot;query&quot;: &quot;status: 500&quot;
     *   }
     * }</p>
     */
    @NameInMap("action")
    public java.util.Map<String, ?> action;

    /**
     * <p>The chart display configuration.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *   &quot;xAxis&quot;: [&quot;time&quot;],
     *   &quot;yAxis&quot;: [&quot;count&quot;],
     *   &quot;xPos&quot;: 0,
     *   &quot;yPos&quot;: 0,
     *   &quot;width&quot;: 10,
     *   &quot;height&quot;: 8,
     *   &quot;showTitle&quot;: true,
     *   &quot;showLegend&quot;: true,
     *   &quot;legendPosition&quot;: &quot;bottom&quot;,
     *   &quot;lineWidth&quot;: 2,
     *   &quot;showPoint&quot;: true,
     *   &quot;fillArea&quot;: false
     * }</p>
     */
    @NameInMap("display")
    public java.util.Map<String, ?> display;

    /**
     * <p>The query configuration.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *   &quot;logstore&quot;: &quot;nginx-access-log&quot;,
     *   &quot;query&quot;: &quot;(*)| SELECT date_format(<strong>time</strong> - <strong>time</strong> % 60, &quot;%H:%i:%s&quot;) as time, count(1) as count GROUP BY time ORDER BY time&quot;,
     *   &quot;timeSpanType&quot;: &quot;Relative&quot;,
     *   &quot;start&quot;: &quot;-1h&quot;,
     *   &quot;end&quot;: &quot;now&quot;
     * }</p>
     */
    @NameInMap("search")
    public java.util.Map<String, ?> search;

    /**
     * <p>The chart title.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>my-chart</p>
     */
    @NameInMap("title")
    public String title;

    /**
     * <p>The chart type.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>linepro</p>
     */
    @NameInMap("type")
    public String type;

    public static Chart build(java.util.Map<String, ?> map) throws Exception {
        Chart self = new Chart();
        return TeaModel.build(map, self);
    }

    public Chart setAction(java.util.Map<String, ?> action) {
        this.action = action;
        return this;
    }
    public java.util.Map<String, ?> getAction() {
        return this.action;
    }

    public Chart setDisplay(java.util.Map<String, ?> display) {
        this.display = display;
        return this;
    }
    public java.util.Map<String, ?> getDisplay() {
        return this.display;
    }

    public Chart setSearch(java.util.Map<String, ?> search) {
        this.search = search;
        return this;
    }
    public java.util.Map<String, ?> getSearch() {
        return this.search;
    }

    public Chart setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

    public Chart setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
