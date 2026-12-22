// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class PrivatePoolOptions extends TeaModel {
    /**
     * <p>The private pool capacity options for instance startup. After an elasticity assurance or capacity reservation takes effect, private pool capacity is generated for you to select when starting instances. Valid values:</p>
     * <ul>
     * <li>Open: open mode. The system automatically matches open private pool capacity. If no eligible private pool capacity is available, public pool resources are used. In this mode, you do not need to specify the PrivatePoolIds parameter.</li>
     * <li>Target: targeted mode. The instance is started by using the specified private pool capacity. If the specified private pool capacity is unavailable, the instance fails to start. In this mode, you must specify a private pool ID, which means the PrivatePoolIds parameter is required.</li>
     * <li>None: no private pool mode. The instance is started without using private pool capacity.
     * Default value: None.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Open</p>
     */
    @NameInMap("MatchCriteria")
    public String matchCriteria;

    /**
     * <p>The list of private pool IDs.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;eap-bp67acfmxazb4****&quot;]</p>
     */
    @NameInMap("PrivatePoolIds")
    public java.util.List<String> privatePoolIds;

    public static PrivatePoolOptions build(java.util.Map<String, ?> map) throws Exception {
        PrivatePoolOptions self = new PrivatePoolOptions();
        return TeaModel.build(map, self);
    }

    public PrivatePoolOptions setMatchCriteria(String matchCriteria) {
        this.matchCriteria = matchCriteria;
        return this;
    }
    public String getMatchCriteria() {
        return this.matchCriteria;
    }

    public PrivatePoolOptions setPrivatePoolIds(java.util.List<String> privatePoolIds) {
        this.privatePoolIds = privatePoolIds;
        return this;
    }
    public java.util.List<String> getPrivatePoolIds() {
        return this.privatePoolIds;
    }

}
