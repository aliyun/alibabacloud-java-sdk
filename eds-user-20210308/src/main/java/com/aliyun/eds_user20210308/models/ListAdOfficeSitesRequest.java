// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class ListAdOfficeSitesRequest extends TeaModel {
    /**
     * <p>The business channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    public static ListAdOfficeSitesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAdOfficeSitesRequest self = new ListAdOfficeSitesRequest();
        return TeaModel.build(map, self);
    }

    public ListAdOfficeSitesRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

}
