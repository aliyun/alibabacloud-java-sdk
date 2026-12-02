// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class CreateRCSMobileCapableTaskRequest extends TeaModel {
    /**
     * <p>The TXT file containing the mobile phone numbers to be queried. You must commit the TXT file by using Base64 encoding. Only 11-digit mobile phone numbers without area codes are supported. The file must not contain a header, and each line must contain only one mobile phone number. A single file can contain up to 100,000 mobile phone numbers.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>MTg4********************DIKMTg4NjgxMDAwMDM=</p>
     */
    @NameInMap("PhoneNumbersFile")
    public String phoneNumbersFile;

    /**
     * <p>The name of the SMS signature.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud 5G Message</p>
     */
    @NameInMap("SignName")
    public String signName;

    /**
     * <p>The template code.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>RCS_SMS_100***52</p>
     */
    @NameInMap("TemplateCode")
    public String templateCode;

    public static CreateRCSMobileCapableTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateRCSMobileCapableTaskRequest self = new CreateRCSMobileCapableTaskRequest();
        return TeaModel.build(map, self);
    }

    public CreateRCSMobileCapableTaskRequest setPhoneNumbersFile(String phoneNumbersFile) {
        this.phoneNumbersFile = phoneNumbersFile;
        return this;
    }
    public String getPhoneNumbersFile() {
        return this.phoneNumbersFile;
    }

    public CreateRCSMobileCapableTaskRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

    public CreateRCSMobileCapableTaskRequest setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
        return this;
    }
    public String getTemplateCode() {
        return this.templateCode;
    }

}
