// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class CreateDashboardRequest extends TeaModel {
    /**
     * <p>The commit message for the initial version. The length cannot exceed 1,024 characters.</p>
     * 
     * <strong>example:</strong>
     * <p>Initialize revenue overview dashboard</p>
     */
    @NameInMap("CommitMessage")
    public String commitMessage;

    /**
     * <p>The description of the dashboard. The length cannot exceed 2,000 characters.</p>
     * 
     * <strong>example:</strong>
     * <p>Displays the daily revenue and order trends of core channels</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The initially confirmed filter value mapping as a JSON object string, where the key is <code>filterId</code>. The size cannot exceed 2 MiB. If not provided, the default filter values are used. If already provided through the uploaded envelope, it must not be passed again.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
     */
    @NameInMap("FilterValues")
    public String filterValues;

    /**
     * <p>The URL name of the dashboard, which must be unique within the current tenant. Only lowercase letters, digits, underscores (<code>_</code>), and hyphens (<code>-</code>) are supported. The length must be 1 to 128 characters. If not provided, the server-generated <code>DashboardId</code> is used by default.</p>
     * 
     * <strong>example:</strong>
     * <p>revenue-dashboard</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The inline dashboard author source JSON string. The size cannot exceed 2 MiB. You must specify either this parameter or <code>SourceUploadId</code>, but not both. For specific fields, refer to the supplementary description of request parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;schemaVersion&quot;:2,&quot;changeOrigin&quot;:&quot;MANUAL&quot;,&quot;html&quot;:&quot;<!doctype html><html><head><title>Dashboard</title>&lt;script src=\&quot;<a href="https://cdn.tailwindcss.com%5C%5C%22%3E">https://cdn.tailwindcss.com\\&quot;&gt;</a></script></head><body>&lt;main data-ada-node-id=\&quot;root\&quot;&gt;<h1>Revenue Overview Dashboard</h1></main></body></html>&quot;,&quot;descriptor&quot;:{&quot;metadata&quot;:{&quot;timeZone&quot;:&quot;Asia/Shanghai&quot;,&quot;viewMode&quot;:&quot;snapshot&quot;},&quot;theme&quot;:{&quot;themeId&quot;:&quot;operating-ledger&quot;,&quot;themeVersion&quot;:1,&quot;colorMode&quot;:&quot;LIGHT&quot;},&quot;filters&quot;:[],&quot;queries&quot;:[],&quot;analysis&quot;:{&quot;modules&quot;:[]},&quot;insightSlots&quot;:[]}}</p>
     */
    @NameInMap("Source")
    public String source;

    /**
     * <p>The ID of the ticket obtained and uploaded through <code>CreateDashboardSourceUpload</code>. You must specify either this parameter or <code>Source</code>, but not both. Repeated calls using the same ticket are idempotent and return the created dashboard.</p>
     * 
     * <strong>example:</strong>
     * <p>dsu_exampleUploadTicketPayload.0123456789abcdef0123456789abcdef0123456789a</p>
     */
    @NameInMap("SourceUploadId")
    public String sourceUploadId;

    /**
     * <p>The display title of the dashboard. The length must be 1 to 128 characters, and it cannot contain only whitespace characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Revenue Overview Dashboard</p>
     */
    @NameInMap("Title")
    public String title;

    public static CreateDashboardRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDashboardRequest self = new CreateDashboardRequest();
        return TeaModel.build(map, self);
    }

    public CreateDashboardRequest setCommitMessage(String commitMessage) {
        this.commitMessage = commitMessage;
        return this;
    }
    public String getCommitMessage() {
        return this.commitMessage;
    }

    public CreateDashboardRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateDashboardRequest setFilterValues(String filterValues) {
        this.filterValues = filterValues;
        return this;
    }
    public String getFilterValues() {
        return this.filterValues;
    }

    public CreateDashboardRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateDashboardRequest setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public CreateDashboardRequest setSourceUploadId(String sourceUploadId) {
        this.sourceUploadId = sourceUploadId;
        return this;
    }
    public String getSourceUploadId() {
        return this.sourceUploadId;
    }

    public CreateDashboardRequest setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

}
