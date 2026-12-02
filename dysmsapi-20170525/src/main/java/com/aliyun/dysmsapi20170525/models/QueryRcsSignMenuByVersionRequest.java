// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class QueryRcsSignMenuByVersionRequest extends TeaModel {
    /**
     * <p>The menu version.</p>
     * <blockquote>
     * <p>You can only query the most recently submitted version, as well as versions that are partially or fully effective.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>RCS_MENU_123410123</p>
     */
    @NameInMap("RcsMenuVersion")
    public String rcsMenuVersion;

    /**
     * <p>The name of the text message signature.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud</p>
     */
    @NameInMap("SignName")
    public String signName;

    public static QueryRcsSignMenuByVersionRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryRcsSignMenuByVersionRequest self = new QueryRcsSignMenuByVersionRequest();
        return TeaModel.build(map, self);
    }

    public QueryRcsSignMenuByVersionRequest setRcsMenuVersion(String rcsMenuVersion) {
        this.rcsMenuVersion = rcsMenuVersion;
        return this;
    }
    public String getRcsMenuVersion() {
        return this.rcsMenuVersion;
    }

    public QueryRcsSignMenuByVersionRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

}
