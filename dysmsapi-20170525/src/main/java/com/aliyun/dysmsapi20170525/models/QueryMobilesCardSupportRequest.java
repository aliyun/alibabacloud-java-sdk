// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class QueryMobilesCardSupportRequest extends TeaModel {
    /**
     * <p>The encryption method for phone numbers. Valid values:</p>
     * <ul>
     * <li>SHA1: SHA1 encryption.</li>
     * <li>NORMAL: No encryption. Phone numbers are transmitted in plaintext.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>NORMAL</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("EncryptType")
    public String encryptType;

    /**
     * <p>The list of phone numbers.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Mobiles")
    public java.util.List<java.util.Map<String, ?>> mobiles;

    /**
     * <p>The code of the card SMS template. You can view the code on the China Mainland Message &gt; <a href="https://dysms.console.aliyun.com/domestic/text/template">Template Management</a> page in the console.</p>
     * <blockquote>
     * <p>The template must be a card SMS template that has been added and approved.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>CARD_SMS_2****</p>
     */
    @NameInMap("TemplateCode")
    public String templateCode;

    public static QueryMobilesCardSupportRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryMobilesCardSupportRequest self = new QueryMobilesCardSupportRequest();
        return TeaModel.build(map, self);
    }

    public QueryMobilesCardSupportRequest setEncryptType(String encryptType) {
        this.encryptType = encryptType;
        return this;
    }
    public String getEncryptType() {
        return this.encryptType;
    }

    public QueryMobilesCardSupportRequest setMobiles(java.util.List<java.util.Map<String, ?>> mobiles) {
        this.mobiles = mobiles;
        return this;
    }
    public java.util.List<java.util.Map<String, ?>> getMobiles() {
        return this.mobiles;
    }

    public QueryMobilesCardSupportRequest setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
        return this;
    }
    public String getTemplateCode() {
        return this.templateCode;
    }

}
