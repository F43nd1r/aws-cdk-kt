package com.faendir.awscdkkt.generated.services.smsvoice

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.smsvoice.CfnVerifiedDestinationNumber
import software.amazon.awscdk.services.smsvoice.CfnVerifiedDestinationNumberProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnVerifiedDestinationNumber(
  id: String,
  props: CfnVerifiedDestinationNumberProps,
  initializer: @AwsCdkDsl CfnVerifiedDestinationNumber.() -> Unit = {},
): CfnVerifiedDestinationNumber = CfnVerifiedDestinationNumber(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnVerifiedDestinationNumber(id: String, initializer: @AwsCdkDsl CfnVerifiedDestinationNumber.Builder.() -> Unit = {}): CfnVerifiedDestinationNumber = CfnVerifiedDestinationNumber.Builder.create(this, id).apply(initializer).build()
