// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dtsai20260401.models;

import com.aliyun.tea.*;

public class WebFetchShrinkRequest extends TeaModel {
    /**
     * <p>The name of the agent.</p>
     * 
     * <strong>example:</strong>
     * <p>codex</p>
     */
    @NameInMap("AgentName")
    public String agentName;

    /**
     * <p>Specifies whether to return a screenshot of the web page. Default value: false. If you set this parameter to true to obtain a web page screenshot, you can read the screenshot by using ScreenshotBase64.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IncludeScreenshot")
    public Boolean includeScreenshot;

    /**
     * <p>The output format. Valid values:</p>
     * <ul>
     * <li><p><strong>markdown</strong>: Markdown format</p>
     * </li>
     * <li><p><strong>html</strong>: HTML format</p>
     * </li>
     * <li><p><strong>text</strong>: plain text format</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>markdown</p>
     */
    @NameInMap("OutputFormat")
    public String outputFormat;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>Reserved. You do not need to specify this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("Reserved")
    public String reservedShrink;

    /**
     * <p>The URL of the target web page to fetch.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://xxx/projects/spring-boot">https://xxx/projects/spring-boot</a></p>
     */
    @NameInMap("Url")
    public String url;

    public static WebFetchShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        WebFetchShrinkRequest self = new WebFetchShrinkRequest();
        return TeaModel.build(map, self);
    }

    public WebFetchShrinkRequest setAgentName(String agentName) {
        this.agentName = agentName;
        return this;
    }
    public String getAgentName() {
        return this.agentName;
    }

    public WebFetchShrinkRequest setIncludeScreenshot(Boolean includeScreenshot) {
        this.includeScreenshot = includeScreenshot;
        return this;
    }
    public Boolean getIncludeScreenshot() {
        return this.includeScreenshot;
    }

    public WebFetchShrinkRequest setOutputFormat(String outputFormat) {
        this.outputFormat = outputFormat;
        return this;
    }
    public String getOutputFormat() {
        return this.outputFormat;
    }

    public WebFetchShrinkRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public WebFetchShrinkRequest setReservedShrink(String reservedShrink) {
        this.reservedShrink = reservedShrink;
        return this;
    }
    public String getReservedShrink() {
        return this.reservedShrink;
    }

    public WebFetchShrinkRequest setUrl(String url) {
        this.url = url;
        return this;
    }
    public String getUrl() {
        return this.url;
    }

}
