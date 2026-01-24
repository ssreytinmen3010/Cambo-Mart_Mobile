package com.ezpass.expressway.api.model

import com.google.gson.annotations.SerializedName

data class ItemsModel (

    @SerializedName("id"         ) var id        : Int?    = null,
    @SerializedName("item_name"  ) var itemName  : String? = null,
    @SerializedName("item_code"  ) var itemCode  : String? = null,
    @SerializedName("note"       ) var note      : String? = null,
    @SerializedName("image_id"   ) var imageId   : Int?    = null,
    @SerializedName("image_url"  ) var imageUrl  : String? = null,
    @SerializedName("created_at" ) var createdAt : String? = null,
    @SerializedName("updated_at" ) var updatedAt : String? = null
)


data class CustomerModel (

    @SerializedName("status" ) var status : Boolean?        = null,
    @SerializedName("data"   ) var data   : ArrayList<Data> = arrayListOf()
)


data class Data (

    @SerializedName("id"                ) var id               : Int?    = null,
    @SerializedName("name"              ) var name             : String? = null,
    @SerializedName("phone"             ) var phone            : String? = null,
    @SerializedName("alternative_phone" ) var alternativePhone : String? = null,
    @SerializedName("vat_customer_id"   ) var vatCustomerId    : String? = null,
    @SerializedName("address"           ) var address          : String? = null,
    @SerializedName("note"              ) var note             : String? = null,
    @SerializedName("created_at"        ) var createdAt        : String? = null,
    @SerializedName("updated_at"        ) var updatedAt        : String? = null,
    @SerializedName("vat_customer"      ) var vatCustomer      : String? = null

)


data class GetItemsModel (

    @SerializedName("status" ) var status : Boolean?         = null,
    @SerializedName("items"  ) var items  : ArrayList<ItemsModel> = arrayListOf()

)