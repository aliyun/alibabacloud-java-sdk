// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateProjectSecurityRequest extends TeaModel {
    /**
     * <p>The request body parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *   &quot;usingAcl&quot;:true,
     *   &quot;usingPolicy&quot;:true,
     *   &quot;objectCreatorHasAccessPermission&quot;:true,
     *   &quot;objectCreatorHasGrantPermission&quot;:true,
     *   &quot;labelSecurity&quot;:true,
     *   &quot;enableDownloadPrivilege&quot;:true,
     *   &quot;projectProtection&quot;:
     *   {
     *   &quot;protected&quot;: true/false
     *   &quot;exceptionPolicy&quot;:&quot;&quot;
     *   },</p>
     * <p>}</p>
     */
    @NameInMap("body")
    public String body;

    public static UpdateProjectSecurityRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateProjectSecurityRequest self = new UpdateProjectSecurityRequest();
        return TeaModel.build(map, self);
    }

    public UpdateProjectSecurityRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

}
