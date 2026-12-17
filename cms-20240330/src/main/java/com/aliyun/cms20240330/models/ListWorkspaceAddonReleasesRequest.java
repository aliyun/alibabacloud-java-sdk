// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListWorkspaceAddonReleasesRequest extends TeaModel {
    /**
     * <p>The list of add-on names to query. You can specify 1 to 50 unique names.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;cloud-acs-ecs-monitor&quot;]</p>
     */
    @NameInMap("addonName")
    public java.util.List<String> addonName;

    /**
     * <p>The environment type. You can specify only one environment type per query. All returned releases belong to this environment type.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Cloud</p>
     */
    @NameInMap("envType")
    public String envType;

    /**
     * <p>The maximum number of releases to return on each page. If this parameter is omitted or set to 0, the default value 100 is used. The maximum value is 1000.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Do not specify this parameter for the first request. For subsequent requests, use the nextToken value returned from the previous page. An empty response indicates that no more pages are available. The example only shows the format. Do not construct the token manually.</p>
     * 
     * <strong>example:</strong>
     * <p>MDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDowLjE2NS4w</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListWorkspaceAddonReleasesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListWorkspaceAddonReleasesRequest self = new ListWorkspaceAddonReleasesRequest();
        return TeaModel.build(map, self);
    }

    public ListWorkspaceAddonReleasesRequest setAddonName(java.util.List<String> addonName) {
        this.addonName = addonName;
        return this;
    }
    public java.util.List<String> getAddonName() {
        return this.addonName;
    }

    public ListWorkspaceAddonReleasesRequest setEnvType(String envType) {
        this.envType = envType;
        return this;
    }
    public String getEnvType() {
        return this.envType;
    }

    public ListWorkspaceAddonReleasesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListWorkspaceAddonReleasesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}
