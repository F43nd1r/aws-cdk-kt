package com.faendir.awscdkkt.generated.services.connectcampaigns

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.connectcampaigns.CfnCampaign
import software.amazon.awscdk.services.connectcampaigns.CfnCampaignProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCampaign(
  id: String,
  props: CfnCampaignProps,
  initializer: @AwsCdkDsl CfnCampaign.() -> Unit = {},
): CfnCampaign = CfnCampaign(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCampaign(id: String, initializer: @AwsCdkDsl CfnCampaign.Builder.() -> Unit = {}): CfnCampaign = CfnCampaign.Builder.create(this, id).apply(initializer).build()
