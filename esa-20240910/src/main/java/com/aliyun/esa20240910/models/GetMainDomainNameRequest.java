// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class GetMainDomainNameRequest extends TeaModel {
    /**
     * <p>The name of the site. Set the value to the name of a site that is added to Edge Security Acceleration (ESA) within the current account. You can call the <a href="~~ListSites~~">ListSites</a> operation to query site names. If the site does not exist, the operation returns a 404 SiteNotFound error.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>sub.example.com</p>
     */
    @NameInMap("SiteName")
    public String siteName;

    public static GetMainDomainNameRequest build(java.util.Map<String, ?> map) throws Exception {
        GetMainDomainNameRequest self = new GetMainDomainNameRequest();
        return TeaModel.build(map, self);
    }

    public GetMainDomainNameRequest setSiteName(String siteName) {
        this.siteName = siteName;
        return this;
    }
    public String getSiteName() {
        return this.siteName;
    }

}
