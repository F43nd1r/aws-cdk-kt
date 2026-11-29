package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.ec2.WindowsImage
import software.amazon.awscdk.services.ec2.WindowsVersion

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildWindowsImage(version: WindowsVersion, initializer: @AwsCdkDsl WindowsImage.Builder.() -> Unit = {}): WindowsImage = WindowsImage.Builder.create(version).apply(initializer).build()
