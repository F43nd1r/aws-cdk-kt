package com.faendir.awscdkkt.generated.services.scheduler.targets

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.scheduler.targets.Ec2TaskProps

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildEc2TaskProps(initializer: @AwsCdkDsl Ec2TaskProps.Builder.() -> Unit = {}): Ec2TaskProps = Ec2TaskProps.Builder().apply(initializer).build()
