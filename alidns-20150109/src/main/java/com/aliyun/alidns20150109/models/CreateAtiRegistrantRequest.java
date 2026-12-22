// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class CreateAtiRegistrantRequest extends TeaModel {
    /**
     * <p>The country or region to which the registrant belongs. Specify a two-letter country or region code based on GB/T 2659.1-2022.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>China</p>
     */
    @NameInMap("Cc")
    public String cc;

    /**
     * <p>The city where the registrant is located. The city name can be up to 255 characters in length. If the country is China, the city name must comply with GB/T 2260-2007.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Hangzhou</p>
     */
    @NameInMap("City")
    public String city;

    /**
     * <p>Ensures the idempotence of the request. Generate a unique value from your client to ensure that the value is unique across different requests. ClientToken supports only ASCII characters and can be up to 64 characters in length.</p>
     * <blockquote>
     * <p>If you do not specify this parameter, the system automatically uses the RequestId of the API request as the ClientToken. The RequestId of each API request may vary.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>eyJhbGciOiJIUzI1NiIsInR5cC.....</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The identity document number of the registrant. The number can be up to 50 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>110123456789122341</p>
     */
    @NameInMap("DocumentCode")
    public String documentCode;

    /**
     * <p>The Base64-encoded image of the identity document of the registrant. The original file size must be 50 KB to 3 MB.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Identity document image</p>
     */
    @NameInMap("DocumentImage")
    public String documentImage;

    /**
     * <p>The type of the identity document of the registrant.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Field</th>
     * <th>Description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td>SFZ</td>
     * <td>Resident Identity Card</td>
     * </tr>
     * <tr>
     * <td>HZ</td>
     * <td>Passport</td>
     * </tr>
     * <tr>
     * <td>ORG</td>
     * <td>Organization Code Certificate</td>
     * </tr>
     * <tr>
     * <td>YYZZ</td>
     * <td>Business License</td>
     * </tr>
     * <tr>
     * <td>BDDM</td>
     * <td>Military Unit Code</td>
     * </tr>
     * <tr>
     * <td>CHNSHXYD</td>
     * <td>Unified Social Credit Code Certificate of the People&quot;s Republic of China</td>
     * </tr>
     * <tr>
     * <td>GAJMTX</td>
     * <td>Mainland Travel Permit for Hong Kong and Macao Residents</td>
     * </tr>
     * <tr>
     * <td>GAJZZ</td>
     * <td>Residence Permit for Hong Kong and Macao Residents</td>
     * </tr>
     * <tr>
     * <td>GATLYCZD</td>
     * <td>Approval and Registration Certificate for Resident Representative Offices of Tourism Departments in Hong Kong, Macao, and Taiwan Regions</td>
     * </tr>
     * <tr>
     * <td>GAXWZNDJ</td>
     * <td>Registration Certificate for Resident Journalist Offices of Hong Kong and Macao News Agencies in the Mainland</td>
     * </tr>
     * <tr>
     * <td>GZJGZY</td>
     * <td>Notary Public Practice Certificate</td>
     * </tr>
     * <tr>
     * <td>JDDWFW</td>
     * <td>License for Paid External Services of Military Units</td>
     * </tr>
     * <tr>
     * <td>JGZ</td>
     * <td>Military Officer Certificate</td>
     * </tr>
     * <tr>
     * <td>JJHFR</td>
     * <td>Registration Certificate for Foundation Legal Persons</td>
     * </tr>
     * <tr>
     * <td>LSZY</td>
     * <td>Law Firm Practice License</td>
     * </tr>
     * <tr>
     * <td>MBFQY</td>
     * <td>Registration Certificate for Private Non-Enterprise Units</td>
     * </tr>
     * <tr>
     * <td>MBXXBX</td>
     * <td>School Running License for Private Schools</td>
     * </tr>
     * <tr>
     * <td>NCJTJJZZ</td>
     * <td>Registration Certificate for Rural Collective Economic Organizations</td>
     * </tr>
     * <tr>
     * <td>QTTYDM</td>
     * <td>Other - Unified Social Credit Code</td>
     * </tr>
     * <tr>
     * <td>SFJD</td>
     * <td>Judicial Appraisal License</td>
     * </tr>
     * <tr>
     * <td>SHTTFR</td>
     * <td>Registration Certificate for Social Group Legal Persons</td>
     * </tr>
     * <tr>
     * <td>SHFWJG</td>
     * <td>Registration Certificate for Social Service Agencies</td>
     * </tr>
     * <tr>
     * <td>SYDWFR</td>
     * <td>Legal Person Certificate for Public Institutions</td>
     * </tr>
     * <tr>
     * <td>TYDM</td>
     * <td>Unified Social Credit Code Certificate</td>
     * </tr>
     * <tr>
     * <td>YLJGZY</td>
     * <td>Medical Institution Practice License</td>
     * </tr>
     * <tr>
     * <td>ZCWYHDJZ</td>
     * <td>Registration Certificate for Arbitration Commissions</td>
     * </tr>
     * <tr>
     * <td>ZJCS</td>
     * <td>Registration Certificate for Religious Activity Venues</td>
     * </tr>
     * <tr>
     * <td>BJWSXX</td>
     * <td>School Running License for Children&quot;s Schools of Foreign Diplomatic Missions in Beijing</td>
     * </tr>
     * <tr>
     * <td>JWJG</td>
     * <td>Certificate of Overseas Institution</td>
     * </tr>
     * <tr>
     * <td>JWFZFDBJ</td>
     * <td>Registration Certificate for Representative Offices of Overseas Non-Governmental Organizations</td>
     * </tr>
     * <tr>
     * <td>WGCZJG</td>
     * <td>Registration Certificate for Resident Representative Offices of Foreign Enterprises</td>
     * </tr>
     * <tr>
     * <td>WGZHWH</td>
     * <td>Registration Certificate for Foreign Cultural Centers in China</td>
     * </tr>
     * <tr>
     * <td>WGZHXWJG</td>
     * <td>Certificate for Foreign News Agencies in China</td>
     * </tr>
     * <tr>
     * <td>WJLSFZ</td>
     * <td>Foreign Permanent Resident ID Card</td>
     * </tr>
     * <tr>
     * <td>WLCZJG</td>
     * <td>Approval and Registration Certificate for Resident Representative Offices of Foreign Government Tourism Departments</td>
     * </tr>
     * <tr>
     * <td>QT</td>
     * <td>Other</td>
     * </tr>
     * </tbody></table>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SFZ</p>
     */
    @NameInMap("DocumentType")
    public String documentType;

    /**
     * <p>The email address. The email address can be up to 300 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="mailto:example@example.com">example@example.com</a></p>
     */
    @NameInMap("Email")
    public String email;

    /**
     * <p>The name of the registrant. The name can be up to 255 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>John Doe</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The contact phone number of the registrant. The phone number can be up to 128 characters in length. If the country is China, the area code for non-mobile phone numbers must match the city.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>13112345678</p>
     */
    @NameInMap("Phone")
    public String phone;

    /**
     * <p>The province where the registrant is located. The province name can be up to 255 characters in length. If the country is China, the province name must comply with GB/T 2260-2007.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Zhejiang</p>
     */
    @NameInMap("State")
    public String state;

    /**
     * <p>The street address of the registrant. The address can be up to 255 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>XX District, XX Street</p>
     */
    @NameInMap("Street")
    public String street;

    public static CreateAtiRegistrantRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAtiRegistrantRequest self = new CreateAtiRegistrantRequest();
        return TeaModel.build(map, self);
    }

    public CreateAtiRegistrantRequest setCc(String cc) {
        this.cc = cc;
        return this;
    }
    public String getCc() {
        return this.cc;
    }

    public CreateAtiRegistrantRequest setCity(String city) {
        this.city = city;
        return this;
    }
    public String getCity() {
        return this.city;
    }

    public CreateAtiRegistrantRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateAtiRegistrantRequest setDocumentCode(String documentCode) {
        this.documentCode = documentCode;
        return this;
    }
    public String getDocumentCode() {
        return this.documentCode;
    }

    public CreateAtiRegistrantRequest setDocumentImage(String documentImage) {
        this.documentImage = documentImage;
        return this;
    }
    public String getDocumentImage() {
        return this.documentImage;
    }

    public CreateAtiRegistrantRequest setDocumentType(String documentType) {
        this.documentType = documentType;
        return this;
    }
    public String getDocumentType() {
        return this.documentType;
    }

    public CreateAtiRegistrantRequest setEmail(String email) {
        this.email = email;
        return this;
    }
    public String getEmail() {
        return this.email;
    }

    public CreateAtiRegistrantRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateAtiRegistrantRequest setPhone(String phone) {
        this.phone = phone;
        return this;
    }
    public String getPhone() {
        return this.phone;
    }

    public CreateAtiRegistrantRequest setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

    public CreateAtiRegistrantRequest setStreet(String street) {
        this.street = street;
        return this;
    }
    public String getStreet() {
        return this.street;
    }

}
