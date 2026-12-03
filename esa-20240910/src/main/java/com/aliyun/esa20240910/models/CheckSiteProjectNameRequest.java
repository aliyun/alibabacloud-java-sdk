// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class CheckSiteProjectNameRequest extends TeaModel {
    /**
     * <p>The project name of the real-time log task. The name can contain only hyphens and cannot contain underscores. For the length range and naming rules, see examples such as &quot;ali-dcdn-log-56&quot;.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ali-dcdn-log-56</p>
     */
    @NameInMap("ProjectName")
    public String projectName;

    /**
     * <p>The site ID. You can obtain the site ID by calling the <a href="https://help.aliyun.com/document_detail/2850189.html">ListSites</a> operation. You must specify this parameter when checking the project name of a real-time log task. If this parameter is not specified, the API returns an InvalidParameter(400) error.</p>
     * 
     * <strong>example:</strong>
     * <p>12312312213212</p>
     */
    @NameInMap("SiteId")
    public Long siteId;

    public static CheckSiteProjectNameRequest build(java.util.Map<String, ?> map) throws Exception {
        CheckSiteProjectNameRequest self = new CheckSiteProjectNameRequest();
        return TeaModel.build(map, self);
    }

    public CheckSiteProjectNameRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public CheckSiteProjectNameRequest setSiteId(Long siteId) {
        this.siteId = siteId;
        return this;
    }
    public Long getSiteId() {
        return this.siteId;
    }

}
