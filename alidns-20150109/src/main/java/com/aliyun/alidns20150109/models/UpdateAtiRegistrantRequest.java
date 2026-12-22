// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class UpdateAtiRegistrantRequest extends TeaModel {
    /**
     * <p>The country.</p>
     * 
     * <strong>example:</strong>
     * <p>China</p>
     */
    @NameInMap("Cc")
    public String cc;

    /**
     * <p>The city.</p>
     * 
     * <strong>example:</strong>
     * <p>Hangzhou</p>
     */
    @NameInMap("City")
    public String city;

    /**
     * <p>The client token that is used to ensure the idempotence of the request. You can use the client to generate the token, but you must make sure that the token is unique among different requests. The token can contain only ASCII characters and cannot exceed 64 characters in length.</p>
     * <p>If you do not specify this parameter, the system automatically uses the RequestId of the API request as the client token. The RequestId of each API request may be different.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJhbGciOiJIUzI1NiIsInR5cC.....</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The identity document number of the registrant. The number cannot exceed 50 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>11011239900307663x</p>
     */
    @NameInMap("DocumentCode")
    public String documentCode;

    /**
     * <p>The Base64-encoded image of the identity document of the registrant. The original file size must be 50 KB to 3 MB.</p>
     * 
     * <strong>example:</strong>
     * <p>Identity document image</p>
     */
    @NameInMap("DocumentImage")
    public String documentImage;

    /**
     * <p>The type of the identity document of the registrant. For more information, see the appendix for identity document types.</p>
     * 
     * <strong>example:</strong>
     * <p>SFZ</p>
     */
    @NameInMap("DocumentType")
    public String documentType;

    /**
     * <p>The email address. The email address cannot exceed 300 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="mailto:example@example.com">example@example.com</a></p>
     */
    @NameInMap("Email")
    public String email;

    /**
     * <p>The name of the registrant. The name cannot exceed 255 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>John Doe</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The phone number of the registrant. The phone number cannot exceed 128 characters in length. If the country is China, the area code for non-mobile phone numbers must match the city.</p>
     * 
     * <strong>example:</strong>
     * <p>13112345678</p>
     */
    @NameInMap("Phone")
    public String phone;

    /**
     * <p>The ID of the real-name registrant.</p>
     * 
     * <strong>example:</strong>
     * <p>2072277378616354816</p>
     */
    @NameInMap("RegistrantId")
    public String registrantId;

    /**
     * <p>The state.</p>
     * 
     * <strong>example:</strong>
     * <p>Zhejiang Province</p>
     */
    @NameInMap("State")
    public String state;

    /**
     * <p>The street.</p>
     * 
     * <strong>example:</strong>
     * <p>XX District, XX Street</p>
     */
    @NameInMap("Street")
    public String street;

    public static UpdateAtiRegistrantRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAtiRegistrantRequest self = new UpdateAtiRegistrantRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAtiRegistrantRequest setCc(String cc) {
        this.cc = cc;
        return this;
    }
    public String getCc() {
        return this.cc;
    }

    public UpdateAtiRegistrantRequest setCity(String city) {
        this.city = city;
        return this;
    }
    public String getCity() {
        return this.city;
    }

    public UpdateAtiRegistrantRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public UpdateAtiRegistrantRequest setDocumentCode(String documentCode) {
        this.documentCode = documentCode;
        return this;
    }
    public String getDocumentCode() {
        return this.documentCode;
    }

    public UpdateAtiRegistrantRequest setDocumentImage(String documentImage) {
        this.documentImage = documentImage;
        return this;
    }
    public String getDocumentImage() {
        return this.documentImage;
    }

    public UpdateAtiRegistrantRequest setDocumentType(String documentType) {
        this.documentType = documentType;
        return this;
    }
    public String getDocumentType() {
        return this.documentType;
    }

    public UpdateAtiRegistrantRequest setEmail(String email) {
        this.email = email;
        return this;
    }
    public String getEmail() {
        return this.email;
    }

    public UpdateAtiRegistrantRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateAtiRegistrantRequest setPhone(String phone) {
        this.phone = phone;
        return this;
    }
    public String getPhone() {
        return this.phone;
    }

    public UpdateAtiRegistrantRequest setRegistrantId(String registrantId) {
        this.registrantId = registrantId;
        return this;
    }
    public String getRegistrantId() {
        return this.registrantId;
    }

    public UpdateAtiRegistrantRequest setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

    public UpdateAtiRegistrantRequest setStreet(String street) {
        this.street = street;
        return this;
    }
    public String getStreet() {
        return this.street;
    }

}
