// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210901.models;

import com.aliyun.tea.*;

public class ModifyShareImageRequest extends TeaModel {
    /**
     * <p>The list of destination Alibaba Cloud account IDs to which you want to share the image. When you call this operation, you must specify at least one of AddAccount and RemoveAccount, and at least one of the lists must not be empty. If both lists are empty (not specifying a parameter is also considered empty), the operation returns the InvalidParameter.AddAccount/RemoveAccount error.</p>
     */
    @NameInMap("AddAccount")
    public java.util.List<Long> addAccount;

    /**
     * <p>The business line. Only the Enterprise Edition scenario is supported. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("BizType")
    public Integer bizType;

    /**
     * <p>The ID of the source image.</p>
     * 
     * <strong>example:</strong>
     * <p>img-bp13mu****</p>
     */
    @NameInMap("ImageId")
    public String imageId;

    /**
     * <p>The product type, such as cloud desktop, cloud application, or workstation.</p>
     * 
     * <strong>example:</strong>
     * <p>CloudDesktop</p>
     */
    @NameInMap("ProductType")
    public String productType;

    /**
     * <p>The list of destination Alibaba Cloud account IDs from which you want to cancel image sharing. When you call this operation, you must specify at least one of AddAccount and RemoveAccount, and at least one of the lists must not be empty. If both lists are empty (not specifying a parameter is also considered empty), the operation returns the InvalidParameter.AddAccount/RemoveAccount error.</p>
     */
    @NameInMap("RemoveAccount")
    public java.util.List<Long> removeAccount;

    public static ModifyShareImageRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyShareImageRequest self = new ModifyShareImageRequest();
        return TeaModel.build(map, self);
    }

    public ModifyShareImageRequest setAddAccount(java.util.List<Long> addAccount) {
        this.addAccount = addAccount;
        return this;
    }
    public java.util.List<Long> getAddAccount() {
        return this.addAccount;
    }

    public ModifyShareImageRequest setBizType(Integer bizType) {
        this.bizType = bizType;
        return this;
    }
    public Integer getBizType() {
        return this.bizType;
    }

    public ModifyShareImageRequest setImageId(String imageId) {
        this.imageId = imageId;
        return this;
    }
    public String getImageId() {
        return this.imageId;
    }

    public ModifyShareImageRequest setProductType(String productType) {
        this.productType = productType;
        return this;
    }
    public String getProductType() {
        return this.productType;
    }

    public ModifyShareImageRequest setRemoveAccount(java.util.List<Long> removeAccount) {
        this.removeAccount = removeAccount;
        return this;
    }
    public java.util.List<Long> getRemoveAccount() {
        return this.removeAccount;
    }

}
