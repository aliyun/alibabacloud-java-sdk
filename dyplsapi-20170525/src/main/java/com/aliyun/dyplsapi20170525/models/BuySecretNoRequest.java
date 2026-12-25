// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dyplsapi20170525.models;

import com.aliyun.tea.*;

public class BuySecretNoRequest extends TeaModel {
    /**
     * <p>The location of the phone number.</p>
     * <blockquote>
     * <ul>
     * <li>Currently, only locations in the Chinese mainland are supported.</li>
     * <li>95 numbers are not region-specific. If you purchase a 95 number, set this parameter to <strong>Nationwide</strong>.</li>
     * </ul>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Hangzhou</p>
     */
    @NameInMap("City")
    public String city;

    /**
     * <p>Specifies whether to place the phone number in the display number pool.</p>
     * <blockquote>
     * <p>This parameter takes effect only for customers who have enabled the number display feature.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("DisplayPool")
    public Boolean displayPool;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The key of the number pool. Logon to the <a href="https://dypls.console.aliyun.com/dypls.htm#/account">Phone Number Privacy Protection console</a> and view the number pool key in the <strong>Number Pool Management</strong> section.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>FC123456</p>
     */
    @NameInMap("PoolKey")
    public String poolKey;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The prefix of the phone number. When you purchase a phone number, if you specify <strong>SecretNo</strong>, the system performs a fuzzy match on phone numbers based on the specified prefix.</p>
     * <blockquote>
     * <p>You can specify a prefix of up to 18 digits.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>130</p>
     */
    @NameInMap("SecretNo")
    public String secretNo;

    /**
     * <p>The type of the phone number. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: virtual operator number, such as 170 or 171.</li>
     * <li><strong>2</strong>: carrier number.</li>
     * <li><strong>3</strong>: 95 number.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SpecId")
    public Long specId;

    public static BuySecretNoRequest build(java.util.Map<String, ?> map) throws Exception {
        BuySecretNoRequest self = new BuySecretNoRequest();
        return TeaModel.build(map, self);
    }

    public BuySecretNoRequest setCity(String city) {
        this.city = city;
        return this;
    }
    public String getCity() {
        return this.city;
    }

    public BuySecretNoRequest setDisplayPool(Boolean displayPool) {
        this.displayPool = displayPool;
        return this;
    }
    public Boolean getDisplayPool() {
        return this.displayPool;
    }

    public BuySecretNoRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public BuySecretNoRequest setPoolKey(String poolKey) {
        this.poolKey = poolKey;
        return this;
    }
    public String getPoolKey() {
        return this.poolKey;
    }

    public BuySecretNoRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public BuySecretNoRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public BuySecretNoRequest setSecretNo(String secretNo) {
        this.secretNo = secretNo;
        return this;
    }
    public String getSecretNo() {
        return this.secretNo;
    }

    public BuySecretNoRequest setSpecId(Long specId) {
        this.specId = specId;
        return this;
    }
    public Long getSpecId() {
        return this.specId;
    }

}
