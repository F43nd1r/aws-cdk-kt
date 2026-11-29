package com.faendir.awscdkkt.generated.services.macie

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.macie.CfnCustomDataIdentifier
import software.amazon.awscdk.services.macie.CfnCustomDataIdentifierProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCustomDataIdentifier(
  id: String,
  props: CfnCustomDataIdentifierProps,
  initializer: @AwsCdkDsl CfnCustomDataIdentifier.() -> Unit = {},
): CfnCustomDataIdentifier = CfnCustomDataIdentifier(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCustomDataIdentifier(id: String, initializer: @AwsCdkDsl CfnCustomDataIdentifier.Builder.() -> Unit = {}): CfnCustomDataIdentifier = CfnCustomDataIdentifier.Builder.create(this, id).apply(initializer).build()
