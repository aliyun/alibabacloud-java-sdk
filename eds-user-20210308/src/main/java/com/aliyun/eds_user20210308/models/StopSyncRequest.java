// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class StopSyncRequest extends TeaModel {
    /**
     * <p>The enterprise AD domain name.</p>
     * 
     * <strong>example:</strong>
     * <p>ad.example.com</p>
     */
    @NameInMap("AdDomain")
    public String adDomain;

    /**
     * <p>The channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The ID of the identity provider.</p>
     * 
     * <strong>example:</strong>
     * <p>idp-hlyexfvwert9m8****</p>
     */
    @NameInMap("IdpId")
    public String idpId;

    /**
     * <p>The ID of the office network.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou+dir-363353****</p>
     */
    @NameInMap("OfficeSiteId")
    public String officeSiteId;

    public static StopSyncRequest build(java.util.Map<String, ?> map) throws Exception {
        StopSyncRequest self = new StopSyncRequest();
        return TeaModel.build(map, self);
    }

    public StopSyncRequest setAdDomain(String adDomain) {
        this.adDomain = adDomain;
        return this;
    }
    public String getAdDomain() {
        return this.adDomain;
    }

    public StopSyncRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public StopSyncRequest setIdpId(String idpId) {
        this.idpId = idpId;
        return this;
    }
    public String getIdpId() {
        return this.idpId;
    }

    public StopSyncRequest setOfficeSiteId(String officeSiteId) {
        this.officeSiteId = officeSiteId;
        return this;
    }
    public String getOfficeSiteId() {
        return this.officeSiteId;
    }

}
