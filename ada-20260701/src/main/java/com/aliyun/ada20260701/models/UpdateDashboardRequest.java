// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class UpdateDashboardRequest extends TeaModel {
    /**
     * <p>The version commit message.</p>
     * 
     * <strong>example:</strong>
     * <p>Adjust the auto-refresh interval to 30 seconds</p>
     */
    @NameInMap("CommitMessage")
    public String commitMessage;

    /**
     * <p>The dashboard ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dash_0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("DashboardId")
    public String dashboardId;

    /**
     * <p>The new description of the dashboard. The length cannot exceed 2,000 characters. Pass an empty string to clear the description.</p>
     * 
     * <strong>example:</strong>
     * <p>Displays quarterly revenue and year-over-year changes by region</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>Pass the current <code>Revision</code> of the dashboard as is for optimistic lock validation. If it does not match, a <code>409 Conflict.ResourceVersion</code> error is returned.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dash_0123456789abcdef0123456789abcdef.2</p>
     */
    @NameInMap("ExpectedRevision")
    public String expectedRevision;

    /**
     * <p>The confirmed filter values JSON string.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
     */
    @NameInMap("FilterValues")
    public String filterValues;

    /**
     * <p>The URL name.</p>
     * 
     * <strong>example:</strong>
     * <p>revenue-overview</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The partial change patch JSON string.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;meta&quot;:{&quot;refreshIntervalSeconds&quot;:30}}</p>
     */
    @NameInMap("Patch")
    public String patch;

    /**
     * <p>The inline author source code JSON string.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;schemaVersion&quot;:2,&quot;changeOrigin&quot;:&quot;MANUAL&quot;,&quot;html&quot;:&quot;<!doctype html><html><head><title>Dashboard</title>&lt;script src=&quot;<a href="https://cdn.tailwindcss.com%5C%22%3E">https://cdn.tailwindcss.com\&quot;&gt;</a></script></head><body>&lt;main data-ada-node-id=&quot;root&quot;&gt;<h1>Revenue Overview Dashboard</h1></main></body></html>&quot;,&quot;descriptor&quot;:{&quot;metadata&quot;:{&quot;timeZone&quot;:&quot;Asia/Shanghai&quot;,&quot;viewMode&quot;:&quot;snapshot&quot;},&quot;theme&quot;:{&quot;themeId&quot;:&quot;operating-ledger&quot;,&quot;themeVersion&quot;:1,&quot;colorMode&quot;:&quot;LIGHT&quot;},&quot;filters&quot;:[],&quot;queries&quot;:[],&quot;analysis&quot;:{&quot;modules&quot;:[]},&quot;insightSlots&quot;:[]}}</p>
     */
    @NameInMap("Source")
    public String source;

    /**
     * <p>The <code>dsu_</code> prefixed upload ticket ID returned by <code>CreateDashboardSourceUpload</code>. It is used to create a new version for large source code. It is mutually exclusive with <code>Source</code> and <code>Patch</code> (choose one of the three).</p>
     * 
     * <strong>example:</strong>
     * <p>dsu_exampleUploadTicketPayload.0123456789abcdef0123456789abcdef0123456789a</p>
     */
    @NameInMap("SourceUploadId")
    public String sourceUploadId;

    /**
     * <p>The new display title of the dashboard. The length is 1 to 128 characters. It cannot contain only whitespace characters.</p>
     * 
     * <strong>example:</strong>
     * <p>Revenue Overview Dashboard (Quarterly)</p>
     */
    @NameInMap("Title")
    public String title;

    public static UpdateDashboardRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateDashboardRequest self = new UpdateDashboardRequest();
        return TeaModel.build(map, self);
    }

    public UpdateDashboardRequest setCommitMessage(String commitMessage) {
        this.commitMessage = commitMessage;
        return this;
    }
    public String getCommitMessage() {
        return this.commitMessage;
    }

    public UpdateDashboardRequest setDashboardId(String dashboardId) {
        this.dashboardId = dashboardId;
        return this;
    }
    public String getDashboardId() {
        return this.dashboardId;
    }

    public UpdateDashboardRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateDashboardRequest setExpectedRevision(String expectedRevision) {
        this.expectedRevision = expectedRevision;
        return this;
    }
    public String getExpectedRevision() {
        return this.expectedRevision;
    }

    public UpdateDashboardRequest setFilterValues(String filterValues) {
        this.filterValues = filterValues;
        return this;
    }
    public String getFilterValues() {
        return this.filterValues;
    }

    public UpdateDashboardRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateDashboardRequest setPatch(String patch) {
        this.patch = patch;
        return this;
    }
    public String getPatch() {
        return this.patch;
    }

    public UpdateDashboardRequest setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public UpdateDashboardRequest setSourceUploadId(String sourceUploadId) {
        this.sourceUploadId = sourceUploadId;
        return this;
    }
    public String getSourceUploadId() {
        return this.sourceUploadId;
    }

    public UpdateDashboardRequest setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

}
