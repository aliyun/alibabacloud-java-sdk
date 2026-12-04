// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class CreateDomainRequest extends TeaModel {
    /**
     * <p>The domain name. The value must be 1 to 50 characters in length and can contain digits, uppercase letters, lowercase letters, periods (.), and hyphens (-).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>sub.example.com</p>
     */
    @NameInMap("DomainName")
    public String domainName;

    @NameInMap("OwnerId")
    public Long ownerId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The selector field in the DomainKeys Identified Mail (DKIM) protocol, which is used to identify a specific public key.
     * Leave this parameter empty. The system automatically generates a value based on the cluster information.
     * If you manually specify a value, for example, if the sending domain name is sub.example.com and the dkimSelector is set to default, the host record is default._domainkey.sub.</p>
     * <p>Constraints:</p>
     * <ol>
     * <li>The value can be up to 60 characters in length.</li>
     * <li>The value must consist of visible characters.</li>
     * <li>The value cannot start with a hyphen (-).</li>
     * <li>The value cannot end with a hyphen (-).</li>
     * <li>The value cannot contain the following characters: _ :;/!*~.@#$%^&amp;()+=[{]}|?&lt;&gt;,&quot;&quot;\</li>
     * </ol>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("dkimSelector")
    public String dkimSelector;

    public static CreateDomainRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDomainRequest self = new CreateDomainRequest();
        return TeaModel.build(map, self);
    }

    public CreateDomainRequest setDomainName(String domainName) {
        this.domainName = domainName;
        return this;
    }
    public String getDomainName() {
        return this.domainName;
    }

    public CreateDomainRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public CreateDomainRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public CreateDomainRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public CreateDomainRequest setDkimSelector(String dkimSelector) {
        this.dkimSelector = dkimSelector;
        return this;
    }
    public String getDkimSelector() {
        return this.dkimSelector;
    }

}
