package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.CfnSubnetCidrReservation
import software.amazon.awscdk.services.ec2.CfnSubnetCidrReservationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSubnetCidrReservation(
  id: String,
  props: CfnSubnetCidrReservationProps,
  initializer: @AwsCdkDsl CfnSubnetCidrReservation.() -> Unit = {},
): CfnSubnetCidrReservation = CfnSubnetCidrReservation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSubnetCidrReservation(id: String, initializer: @AwsCdkDsl CfnSubnetCidrReservation.Builder.() -> Unit = {}): CfnSubnetCidrReservation = CfnSubnetCidrReservation.Builder.create(this, id).apply(initializer).build()
